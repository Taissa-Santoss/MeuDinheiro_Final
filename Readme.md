# APP Meu Dinheiro
# Nome: Taíssa Vitória Vieira dos Santos - 843597
## Objetivo do APP
Foi desenvolvido um aplicativo de controle financeiro pessoal. O objetivo é mostrar de forma simples, quanto dinheiro entrou no mês, quanto saiu e em quais categorias o dinheiro foi usado.
Os dados são baixados de um arquivo JSON público hospedado neste repositório (`MeuDinheiro/gastos.json`).

## Telas
O app tem três telas:
- Tela 1 - Visão geral: mostra o saldo disponível, o total que entrou, o total que saiu e uma prévia dos três primeiros gastos do mês. 
- O botão "Ver gastos" abre a Tela 2.
- Tela 2 - Gastos: mostra o mês de referência, cada categoria de gasto com o valor e uma barra de percentual sobre o total, e o total gasto.
- Tela 3 - Detalhe do gasto: mostra categoria, valor, forma de pagamento e observação.

Todas as telas dão feedback para cada estado da operação assíncrona: carregando, erro, sucesso e lista vazia.

## Pré-requisitos

- Android Studio: Quail 3 | 2026.1.3
- JDK 11 ou superior
- Android SDK: 37
- Gradle: 25 / Gradle 9.5.0
- Emulador: com Android 13 (API 33) ou superior
- Conexão com a internet, porque os dados são baixados do GitHub
- Git, para clonar o repositório

## Como compilar e executar

1. Clone o repositório:
   git clone https://github.com/Taissa-Santoss/MeuDinheiro_Final.git
2. Abra o Android Studio e escolha File > Open. Selecione a pasta do projeto (a que contém o `settings.gradle.kts`).
3. Aguarde o Gradle Sync terminar. 
4. Escolha onde executar:
    - Emulador: crie um dispositivo com imagem do Android 13 (API 33) ou superior em Device Manager.
5. Selecione o dispositivo na barra superior e clique em Run.

Para gerar o APK de depuração, use Build > Build Bundle(s) / APK(s) > Build APK(s).
