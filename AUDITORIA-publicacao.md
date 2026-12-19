# Auditoria de publicação — Bota Celeste (2026-12-19)

Pacote preparado para GitHub público, **sem publicar e sem gerar jar novo**.
Fonte: `~/workspace/mods/bota-celeste/src` (versão atual 1.1.6); jars históricos
dos arquivos do objetivo Minecraft.

## Conteúdo do pacote (`repo/`)
- 9 arquivos de texto de `src/` (2 Java + 7 JSON) copiados como estão.
- `README.md`, `CHANGELOG.md` (todas as versões, sem inventar detalhe —
  lacunas de registro declaradas), `inventario.csv` (SHA-256 de fontes,
  binários fora do repo e jars), `.gitignore`, esta auditoria.

## Fora do repo (declarado, não escondido)
- 3 texturas PNG de `src/` **não** incluídas: o conector GitHub atual só envia
  texto. Estão inventariadas com hash no CSV para upload manual.
- 10 jars (1.0.0–1.1.6), sem lacunas **não** incluídos no repo: candidatos a *Releases*/tags com
  upload manual, inventariados com hash no CSV.
- Sem Gradle Wrapper/`build.gradle` na fonte original — clone limpo ainda
  não compila; pendência registrada no README, nenhum build inventado.
- `fabric.mod.json` declara licença MIT, mas não há arquivo `LICENSE` —
  pendência registrada, licença não inventada.

## Auditoria de segredos
Varredura em todos os arquivos de texto do pacote (chave privada, token
GitHub/AWS, senha/api-key atribuída, e-mail, caminho pessoal/IP):
**zero ocorrências**. Nenhum `.jar`, `.png`, `.class` ou `.zip` dentro de
`repo/`. O autor `redfu` no `fabric.mod.json` é o nome de autor já
presente na fonte original.

## Para publicar (depende do Davi)
1. Criar repo público vazio `bota-celeste` no GitHub (sem README) e selecionar
   para o Muse na instalação do app.
2. Muse envia os arquivos de texto; PNGs e jars/Releases são upload
   manual (ou outro acesso).
3. Decidir licença e adicionar `LICENSE`; adicionar build Gradle para
   clone compilável.
