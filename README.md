# 🐘 Zoo Digital - Gerenciador de Animais (Java)

Este projeto é uma aplicação de console (CLI) para gerenciamento de um zoológico, desenvolvida em Java. O objetivo principal é aplicar e demonstrar conceitos fundamentais de **Programação Orientada a Objetos (POO)** de forma prática e robusta.
---

## 🚀 Conceitos de POO Aplicados

Este projeto foi estruturado para exercitar os pilares da POO:

* **Herança:** Utilização de uma hierarquia de classes, onde `Animal` é a superclasse base, que se ramifica em classes abstratas (`Mamifero`, `Ave`, `Peixe`, `Reptil`) e, finalmente, em classes concretas (`Cachorro`, `Pato`, `Pirarucu`, `CobraCoral`, etc.).
* **Polimorfismo:** Demonstrado na funcionalidade "Listar Todos os Animais", onde métodos como `emitirSom()` e `comer()` são chamados a partir de uma lista de `Animal` (`List<Animal>`), executando a implementação específica de cada subclasse.
* **Abstração:** Classes como `Animal`, `Mamifero`, `Ave`, `Peixe` e `Reptil` são `abstract`, definindo contratos e atributos comuns que as classes filhas devem implementar ou herdar.
* **Encapsulamento:** Atributos são protegidos ( `private` ou `protected`), e o acesso a eles é feito através de métodos públicos (`getters`/`setters`), garantindo a integridade dos dados.
* **Interfaces:** Uso de interfaces (`Corredor`, `Nadador`, `Voador`, `Predador`) para definir comportamentos (contratos) que podem ser implementados por diferentes classes, mesmo que não pertençam à mesma linha de herança.
* **Casting (Upcasting e Downcasting):**
    * **Upcasting:** Ocorre ao adicionar um objeto de uma subclasse (ex: `Cachorro`) a uma lista da superclasse (`List<Animal>`).
    * **Downcasting Seguro:** Utilizado nas listagens de comportamento (ex: `listarAnimaisNadadores`). O operador `instanceof` é usado para verificar o tipo antes de fazer o casting seguro para a interface (`(Nadador) animal`) e chamar seu método específico (`nadar()`).
* **Membros Estáticos:** A classe `Animal` possui um atributo `static int contador` e um método `static int getTotalAnimais()` para rastrear o número total de animais instanciados, independentemente do tipo.

## 📋 Funcionalidades do Menu

O sistema opera em um loop contínuo, oferecendo as seguintes opções:

1.  **Cadastrar Animal:** Permite ao usuário adicionar um novo animal, selecionando primeiro o grupo (Mamífero, Ave, Peixe, Réptil) e depois o tipo específico (ex: Cachorro, Pato). O sistema solicita os dados necessários com base no tipo de animal.
2.  **Listar Todos os Animais:** Itera sobre a lista completa de animais, exibindo seus dados (`toString()`) e invocando seus métodos polimórficos (`emitirSom()`, `comer()`).
3.  **Listar Animais Corredores:** Filtra e exibe apenas os animais que implementam a interface `Corredor`, chamando o método `correr()`.
4.  **Listar Animais Nadadores:** Filtra e exibe apenas os animais que implementam a interface `Nadador`, chamando o método `nadar()`.
5.  **Listar Animais Voadores:** Filtra e exibe apenas os animais que implementam a interface `Voador`, chamando o método `voar()`.
6.  **Listar Animais Predadores:** Filtra e exibe apenas os animais que implementam a interface `Predador`, chamando o método `cacar()`.
7.  **Exibir Total de Animais:** Exibe o valor do contador `static` da classe `Animal`.
8.  **Sair:** Encerra a aplicação.

## 📂 Estrutura de Pacotes

O projeto é organizado da seguinte forma para garantir a separação de responsabilidades:
zoo-digital/ └── src/ └── br/edu/atitus/bernardo_guimaraes/zoo_digital/ ├── animais/ │ ├── Animal.java (Classe base abstrata) │ ├── Mamifero.java (Abstrata) │ ├── Ave.java (Abstrata) │ ├── Peixe.java (Abstrata) │ ├── Reptil.java (Abstrata) │ ├── Cachorro.java (Concreta) │ ├── Pato.java (Concreta) │ └── ... (e todas as outras 14 classes de animais) │ ├── comportamento/ │ ├── Corredor.java (Interface) │ ├── Nadador.java (Interface) │ ├── Voador.java (Interface) │ └── Predador.java (Interface) │ └── app/ └── ZooDigitalApp.java (Classe principal com o método main e a lógica do menu)

## ⚙️ Como Executar

### Pré-requisitos
* Java Development Kit (JDK) 11 ou superior instalado e configurado no PATH.

### Executando pelo Eclipse (Como você mencionou)
1.  Importe o projeto para o seu Workspace.
2.  Localize o arquivo `ZooDigitalApp.java` no pacote `br.edu.atitus.bernardo_guimaraes.zoo_digital.app`.
3.  Clique com o botão direito no arquivo e selecione **Run As** > **1. Java Application**.

### Executando pelo Terminal (Linha de Comando)

1.  Clone o repositório:
    ```bash
    git clone [URL_DO_SEU_REPOSITORIO]
    cd zoo-digital
    ```

2.  Navegue até a pasta `src` que contém os pacotes:
    ```bash
    cd src
    ```

3.  Compile todos os arquivos `.java` (o comando `find` garante que todos os pacotes sejam compilados):
    ```bash
    javac $(find . -name "*.java")
    # No Windows (PowerShell):
    # javac (Get-ChildItem -Recurse -Filter *.java).FullName
    ```

4.  Execute a classe principal (informando o nome completo do pacote):
    ```bash
    java br.edu.atitus.bernardo_guimaraes.zoo_digital.app.ZooDigitalApp
    ```
