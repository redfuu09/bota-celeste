# Changelog — Bota Celeste

Todas as versões com jar preservado (1.0.0 → 1.1.6). Entradas reconstruídas
em 2026-12-19 a partir dos registros do projeto e da comparação arquivo a
arquivo entre os jars históricos — onde o detalhe não foi registrado na
época, isso está declarado em vez de inventado. Hashes e tamanhos de cada
jar em [`inventario.csv`](inventario.csv).

## [1.1.6] — 2026-12-09
### Corrigido
- Textura de equipamento totalmente opaca fazia as pernas ficarem inteiras
  branco/azul, como uma calça. A textura passou a usar a máscara de
  transparência da bota vanilla recolorida na paleta celeste: cobre só
  tornozelo/pé e a calça do jogador volta a aparecer.
- Estado: compilada e entregue; teste em jogo da correção ainda não
  registrado.

## [1.1.5] — 2026-12-07
### Alterado
- Ajuste na textura de equipamento (`celestial.png`). Detalhe fino não
  registrado na época; confirmado pela comparação entre os jars 1.1.4 e
  1.1.5 (só a textura e a versão mudaram).

## [1.1.4] — 2026-12-07
### Alterado
- Ajuste na textura de equipamento (`celestial.png`). Detalhe fino não
  registrado na época; confirmado pela comparação entre os jars 1.1.3 e
  1.1.4 (só a textura e a versão mudaram).

## [1.1.3] — 2026-12-07
### Alterado
- Ajuste no renderizador cliente das asas/bota (`BotaCelesteClient`).
  Detalhe fino não registrado na época; confirmado pela comparação entre
  os jars 1.1.2 e 1.1.3 (só a classe cliente e a versão mudaram).

## [1.1.2] — 2026-12-07
### Alterado
- Ajustes no renderizador cliente e na textura de equipamento. Detalhe
  fino não registrado na época; confirmado pela comparação entre os jars
  1.1.1 e 1.1.2.

## [1.1.1] — 2026-12-07
### Alterado
- Ajustes no renderizador cliente e na textura de equipamento logo após a
  estreia das asas 3D. Detalhe fino não registrado na época; confirmado
  pela comparação entre os jars 1.1.0 e 1.1.1.

## [1.1.0] — 2026-12-07
### Adicionado
- **Asas 3D de verdade**: renderizador customizado (`ArmorRenderer`) com
  três penas em camadas por bota, branco degradê para azul celeste,
  acompanhando o movimento das pernas. Nova textura `celestial_wing.png` e
  nova classe cliente `BotaCelesteClient`.

## [1.0.2] — 2026-12-07
### Corrigido
- Pernas brancas "em bloco" ao equipar: textura de equipamento refeita
  sobre a base da bota de netherite vanilla, em branco/azul celeste, com
  sola dourada e asa desenhada na lateral. Modelo aprovado pelo Davi.

## [1.0.1] — 2026-12-07
### Corrigido
- Crash na inicialização (`NullPointerException: Item id not set`): o
  registro do item passou a definir o ID antes da criação (`setId`), como
  o Minecraft 26.3 exige.

## [1.0.0] — 2026-12-07
### Adicionado
- Primeira versão: voo estilo criativo no survival ao equipar a bota, com
  dreno de fome enquanto voa e desligamento do voo com fome zerada; dano
  de queda normal.
- Craft: estrela do Nether + 2 membranas de fantasma + élitro + bota de
  netherite; 15% de chance em baús da cidade do End.
- Stats no nível netherite, raridade épica, resistente a fogo, encantável
  como bota comum.
- Textura refeita no formato/sombreamento da bota vanilla (branco/azul
  celeste, detalhe dourado, asinhas de pena) e aprovada pelo Davi ainda
  nesta versão.
