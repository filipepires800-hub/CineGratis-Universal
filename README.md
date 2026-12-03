# CineGrátis Universal — projeto-fonte Android

## O que esta versão já contém
- App Android com entrada para celular e Android TV (Leanback launcher).
- Catálogo local de demonstração com busca por título, gênero e ano.
- Tela de detalhes.
- Player interno usando AndroidX Media3 / ExoPlayer.
- Dois vídeos de demonstração com licença Creative Commons indicada no catálogo.

## O que ainda NÃO está pronto
- Este ZIP é código-fonte, não é APK compilado nem testado em uma TV TCL real.
- O catálogo é pequeno e local. Não existe servidor/backend conectado para adicionar automaticamente os lançamentos de cada ano.
- Não inclui filmes comerciais/lançamentos de cinema sem contrato de distribuição ou autorização.
- Para lançamento público, confirme as licenças, créditos, URLs e compatibilidade dos streams.

## Gerar APK no Android Studio
1. Instale Android Studio: https://developer.android.com/studio
2. Extraia o ZIP e abra a pasta `CineGratisUniversal` no Android Studio.
3. Aguarde o Gradle sincronizar. Use JDK 17 ou a versão recomendada pelo Android Studio.
4. Selecione **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. O APK de debug costuma aparecer em `app/build/outputs/apk/debug/app-debug.apk`.

## Instalar
- Android: transfira o APK para o celular, abra o arquivo e permita a instalação dessa origem quando o sistema solicitar.
- Android TV TCL: transfira por USB ou app de envio de arquivos, abra o APK com um gerenciador compatível e permita a instalação se o modelo/versão aceitar apps externos.

## Como adicionar um filme autorizado
Edite `app/src/main/assets/catalog.json` e adicione um objeto em `movies` com `id`, `title`, `year`, `genres`, `description`, `streamUrl` e `license`.
`streamUrl` deve ser um endereço direto HTTPS de vídeo/stream autorizado (MP4 ou HLS, conforme suporte do dispositivo). Um link de página de streaming não é necessariamente um endereço de vídeo reproduzível.

## Para atualização automática
É necessário criar e hospedar um endpoint HTTPS que entregue o mesmo formato JSON, implementar busca/atualização no app e manter uma rotina editorial para verificar direitos, URLs e disponibilidade. Este projeto ainda não tem esse serviço hospedado.


## Compilar pelo GitHub usando somente o celular
1. Extraia este ZIP no celular (ou use um gerenciador de arquivos que permita selecionar os arquivos internos).
2. No repositório GitHub, envie o CONTEÚDO da pasta `CineGratisUniversal` para a raiz do repositório. Não envie o ZIP inteiro como um único arquivo. Mantenha a pasta `.github/workflows`.
3. Abra a aba **Actions** e selecione **Build CineGratis Universal APK**.
4. Toque em **Run workflow** se o fluxo ainda não tiver iniciado automaticamente.
5. Quando concluir, abra a execução e baixe o artefato `CineGratis-Universal-debug`. O APK estará dentro do ZIP baixado.

O APK gerado é de depuração e serve para testes. Antes de vender, será necessário criar uma versão release assinada, testar nos aparelhos reais e confirmar os direitos de distribuição de cada vídeo.
