# TG Mapper Lite

Projeto Android inicial em Kotlin, preparado para compilação pelo GitHub Actions.

## Como compilar pelo GitHub

1. Crie um repositório novo no GitHub.
2. Envie todos os arquivos e pastas deste projeto para a raiz do repositório.
3. Abra a aba **Actions**.
4. Se necessário, habilite GitHub Actions para o repositório.
5. Execute **Build TG Mapper Lite APK** em **Run workflow**, ou faça um push na branch `main`.
6. Quando terminar, abra a execução e baixe o artefato **TG-Mapper-Lite-APK**.

## O que esta base inclui

- Tela inicial do TG Mapper Lite.
- Atalho para permissões de sobreposição e acessibilidade.
- Painel flutuante simples.
- Serviço de acessibilidade com um gesto de toque de teste.
- Workflow para gerar `app-debug.apk`.

## Limitações importantes

Esta é uma base funcional de projeto e compilação, não um mapeador completo de mouse/teclado. O botão de teste executa apenas um toque de demonstração em coordenadas fixas. Mapeamento real exige implementação de captura/tratamento de entradas, editor de posições e testes por aparelho/jogo. Android e alguns jogos podem bloquear ou limitar gestos simulados. Use apenas em jogos e apps onde isso seja permitido.
