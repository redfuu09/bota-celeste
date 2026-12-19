package com.redfu.botaceleste.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.redfu.botaceleste.BotaCelesteMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class BotaCelesteClient implements ClientModInitializer {
    private static final Identifier BOOT_TEXTURE = Identifier.fromNamespaceAndPath(
            BotaCelesteMod.MOD_ID, "textures/entity/equipment/humanoid/celestial.png");
    private static final Identifier WING_TEXTURE = Identifier.fromNamespaceAndPath(
            BotaCelesteMod.MOD_ID, "textures/entity/celestial_wing.png");

    private PlayerModel armorModel;
    private ModelPart rightWing;
    private ModelPart leftWing;

    @Override
    public void onInitializeClient() {
        MeshDefinition armorMesh = PlayerModel.createArmorMeshSet(
                new CubeDeformation(0.5F), new CubeDeformation(1.0F)).feet();
        armorModel = new PlayerModel(LayerDefinition.create(armorMesh, 64, 32).bakeRoot(), false);
        armorModel.head.visible = false;
        armorModel.hat.visible = false;
        armorModel.body.visible = false;
        armorModel.rightArm.visible = false;
        armorModel.leftArm.visible = false;

        rightWing = buildWing(-1);
        leftWing = buildWing(1);

        ArmorRenderer.register(this::render, BotaCelesteMod.CELESTIAL_BOOTS);
    }

    private void render(PoseStack poseStack, SubmitNodeCollector collector, ItemStack stack,
                        HumanoidRenderState state, EquipmentSlot slot, int light,
                        HumanoidModel<HumanoidRenderState> contextModel) {
        if (slot != EquipmentSlot.FEET) return;
        // Submit leg parts directly with the context model's transforms so the
        // boots and wings follow animation mods (e.g. Punchy Moves) that pose
        // the player model differently from vanilla setupAnim.
        // Render the boot through the player armor model so vanilla and
        // animation mods pose it (hip sway, bent knees) exactly like armor.
        collector.submitModel(armorModel,
                (net.minecraft.client.renderer.entity.state.AvatarRenderState) state,
                poseStack, RenderTypes.armorCutoutNoCull(BOOT_TEXTURE), light, 0, -1);
        submitWing(collector, poseStack, rightWing, contextModel, contextModel.rightLeg, light);
        submitWing(collector, poseStack, leftWing, contextModel, contextModel.leftLeg, light);
    }

    private void submitLeg(SubmitNodeCollector collector, PoseStack poseStack,
                           ModelPart armorLeg, ModelPart leg, int light) {
        // Copy the whole leg subtree pose (including bent segments added by
        // animation mods) part by part; both meshes share the same structure.
        List<ModelPart> armorParts = armorLeg.getAllParts();
        List<ModelPart> legParts = leg.getAllParts();
        int count = Math.min(armorParts.size(), legParts.size());
        for (int i = 0; i < count; i++) {
            ModelPart target = armorParts.get(i);
            ModelPart source = legParts.get(i);
            target.x = source.x;
            target.y = source.y;
            target.z = source.z;
            target.xRot = source.xRot;
            target.yRot = source.yRot;
            target.zRot = source.zRot;
        }
        collector.submitModelPart(armorLeg, poseStack,
                RenderTypes.armorCutoutNoCull(BOOT_TEXTURE), light, 0, null);
    }

    private void submitWing(SubmitNodeCollector collector, PoseStack poseStack,
                            ModelPart wing, HumanoidModel<HumanoidRenderState> contextModel,
                            ModelPart leg, int light) {
        // Compose the leg segment chain so wings sit on the lower leg/boot
        // even when an animation mod bends the knee.
        Matrix4f matrix = new Matrix4f();
        ModelPart root = contextModel.root();
        matrix.translate(root.x, root.y, root.z);
        matrix.rotateXYZ(root.xRot, root.yRot, root.zRot);
        for (ModelPart part : leg.getAllParts()) {
            matrix.translate(part.x, part.y, part.z);
            matrix.rotateXYZ(part.xRot, part.yRot, part.zRot);
        }
        wing.x = matrix.m30();
        wing.y = matrix.m31();
        wing.z = matrix.m32();
        Vector3f euler = matrix.getUnnormalizedRotation(new Quaternionf())
                .getEulerAnglesXYZ(new Vector3f());
        wing.xRot = euler.x;
        wing.yRot = euler.y;
        wing.zRot = euler.z;
        collector.submitModelPart(wing, poseStack,
                RenderTypes.armorCutoutNoCull(WING_TEXTURE), light, 0, null);
    }

    private ModelPart buildWing(int side) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        // Three layered feathers sweeping out and up from the outer side of the boot.
        float[] lengths = {7.0F, 5.5F, 4.0F};
        float[] angles = {-0.10F, -0.42F, -0.74F};
        for (int i = 0; i < lengths.length; i++) {
            float len = lengths[i];
            float x0 = side < 0 ? -len : 0.0F;
            CubeListBuilder cubes = CubeListBuilder.create()
                    .texOffs(0, i * 6)
                    .addBox(x0, -1.0F, -0.5F, len, 2.0F, 1.0F);
            root.addOrReplaceChild("feather" + i, cubes,
                    PartPose.offsetAndRotation(side * 2.0F, 9.5F, 1.0F,
                            0.0F, side * -0.35F, side * angles[i]));
        }
        return LayerDefinition.create(mesh, 32, 32).bakeRoot();
    }
}
