# Cadastro Simples - Android App

## Descrição
**Cadastro Simples** é um aplicativo Android desenvolvido em Java no Android Studio, projetado para realizar o cadastro e exibição de informações pessoais de forma simples e estilizada, sem o uso de banco de dados. O aplicativo possui uma interface amigável com três telas: uma tela inicial com opções de navegação, uma tela de cadastro para inserir dados e uma tela de exibição que apresenta as informações em uma tabela vertical com divisórias horizontais.

## Funcionalidades
- **Tela Inicial**: Contém dois botões que permitem navegar para a tela de cadastro ou para a tela de exibição de informações.
- **Tela de Cadastro**: Permite ao usuário inserir seis campos de informações: Nome, Idade, Email, Telefone, Endereço e Profissão. Inclui validação para garantir que todos os campos sejam preenchidos e que a idade seja um número válido.
- **Tela de Exibição**: Apresenta os dados cadastrados em uma tabela vertical estilizada, com divisórias horizontais separando cada campo (Nome, Idade, Email, Telefone, Endereço, Profissão). Caso não haja dados cadastrados, exibe uma mensagem de alerta.
- **Navegação**: Os dados são passados entre as telas usando `Intent`, sem armazenamento permanente. O usuário pode voltar da tela de exibição para a tela inicial.
- **Design**: Interface moderna com cores suaves, bordas arredondadas nos campos de entrada e na tabela, e suporte a rolagem (via `ScrollView`) para exibir todos os campos em telas menores.

## Tecnologias Utilizadas
- **Linguagem**: Java
- **Plataforma**: Android Studio
- **Componentes**: Activities, LinearLayout, ScrollView, EditText, Button, TextView, View (para divisórias)
- **Recursos de Estilização**: XML com drawables personalizados para bordas arredondadas e cores definidas em `colors.xml`

## Estrutura do Projeto
- **`HomeActivity.java` / `activity_home.xml`**: Tela inicial com botões para navegar ao cadastro ou à exibição.
- **`MainActivity.java` / `activity_main.xml`**: Tela de cadastro com campos para Nome, Idade, Email, Telefone, Endereço e Profissão.
- **`ExibicaoActivity.java` / `activity_exibicao.xml`**: Tela de exibição que mostra os dados em uma tabela vertical.
- **`res/drawable`**: Contém `edittext_background.xml` (estilo dos campos de entrada) e `linha_background.xml` (estilo das linhas da tabela).
- **`res/values/colors.xml`**: Define cores personalizadas, como a cor das divisórias.
- **`AndroidManifest.xml`**: Configura as atividades, com `HomeActivity` como tela inicial e `android:exported` definido corretamente para compatibilidade com Android 12+.

## Como Executar
1. Clone o repositório para o seu ambiente local.
2. Abra o projeto no Android Studio.
3. Certifique-se de que o `compileSdk` e `targetSdk` no `build.gradle` (módulo app) estejam configurados para 31 ou superior.
4. Sincronize o projeto com o Gradle (`File > Sync Project with Gradle Files`).
5. Execute o aplicativo em um emulador ou dispositivo Android.

## Observações
- Os dados são armazenados apenas em memória (via `Intent`) e não persistem após o fechamento do aplicativo.
- O projeto é compatível com Android 12+ devido ao uso do atributo `android:exported` no `AndroidManifest.xml`.
- Validações simples são implementadas (campos obrigatórios e idade numérica), mas podem ser expandidas para formatos específicos (ex.: email ou telefone).

## Licença
Este projeto é de código aberto e está disponível sob a [Licença MIT](LICENSE).
