package br.edu.atitus.bernardo_guimaraes.zoo_digital.app;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.*;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.animais.*;

public class ZooDigitalApp {

    private List<Animal> animais;
    private Scanner scanner;

    public ZooDigitalApp() {
        this.animais = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        ZooDigitalApp zooApp = new ZooDigitalApp();
        zooApp.iniciar();
    }

    public void iniciar() {
        boolean executando = true;

        while (executando) {
            exibirMenu();
            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcao) {
                    case 1:
                        cadastrarAnimal();
                        break;
                    case 2:
                        listarTodosAnimais();
                        break;
                    case 3:
                        listarAnimaisCorredores();
                        break;
                    case 4:
                        listarAnimaisNadadores();
                        break;
                    case 5:
                        listarAnimaisVoadores();
                        break;
                    case 6:
                        listarAnimaisPredadores();
                        break;
                    case 7:
                        exibirTotalAnimais();
                        break;
                    case 0:
                        executando = false;
                        System.out.println("Saindo do Zoo Digital. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); 
            }
        }
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n--- ZOO DIGITAL ---");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos os Animais ");
        System.out.println("3. Listar Animais Corredores");
        System.out.println("4. Listar Animais Nadadores");
        System.out.println("5. Listar Animais Voadores");
        System.out.println("6. Listar Animais Predadores");
        System.out.println("7. Exibir Total de Animais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void cadastrarAnimal() {
        System.out.println("\n--- Cadastrar Animal ---");
        System.out.println("Selecione o GRUPO:");
        System.out.println("1. Mamífero");
        System.out.println("2. Ave");
        System.out.println("3. Peixe");
        System.out.println("4. Réptil");
        System.out.print("Escolha o grupo: ");
        
        int grupo = scanner.nextInt();
        scanner.nextLine(); 

        Animal novoAnimal = null;
        String nome;
        int idade;
        
        String corPenas;
        String tipoAgua;
        boolean temEscama;

        switch (grupo) {
            case 1: 
                System.out.println("\n--- Mamíferos ---");
                System.out.println("1. Cachorro");
                System.out.println("2. Elefante");
                System.out.println("3. Golfinho");
                System.out.println("4. Ornitorrinco");
                System.out.print("Escolha o tipo: ");
                int tipoMamifero = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nome: ");
                nome = scanner.nextLine();
                System.out.print("Idade: ");
                idade = scanner.nextInt();
                scanner.nextLine();

                if (tipoMamifero == 1) {
                    System.out.print("Raça: ");
                    String raca = scanner.nextLine();
                    novoAnimal = new Cachorro(nome, idade, raca);
                
                } else if (tipoMamifero >= 2 && tipoMamifero <= 4) {
                    System.out.print("Tem Pelo? (true/false): ");
                    boolean temPelo = scanner.nextBoolean();
                    scanner.nextLine(); 

                    switch (tipoMamifero) {
                        case 2: 
                            novoAnimal = new Elefante(nome, idade, temPelo);
                            break;
                        case 3: 
                            novoAnimal = new Golfinho(nome, idade, temPelo);
                            break;
                        case 4: 
                            novoAnimal = new Ornitorrinco(nome, idade, temPelo);
                            break;
                    }
                } else {
                     System.out.println("Tipo de mamífero inválido."); 
                     return;
                }
                break; 

            case 2: 
                System.out.println("\n--- Aves ---");
                System.out.println("1. Pato");
                System.out.println("2. Pinguim");
                System.out.println("3. Tucano");
                System.out.println("4. Urubu");
                System.out.print("Escolha o tipo: ");
                int tipoAve = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nome: ");
                nome = scanner.nextLine();
                System.out.print("Idade: ");
                idade = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("Cor das Penas: ");
                corPenas = scanner.nextLine();

                switch (tipoAve) {
                    case 1: 
                        novoAnimal = new Pato(nome, idade, corPenas);
                        break;
                    case 2: 
                        novoAnimal = new Pinguim(nome, idade, corPenas);
                        break;
                    case 3: 
                        novoAnimal = new Tucano(nome, idade, corPenas);
                        break;
                    case 4: 
                        novoAnimal = new Urubu(nome, idade, corPenas);
                        break;
                    default: System.out.println("Tipo de ave inválido."); return;
                }
                break; 

            case 3: 
                System.out.println("\n--- Peixes ---");
                System.out.println("1. Cavala");
                System.out.println("2. Peixe-Morcego");
                System.out.println("3. Pirarucu");
                System.out.println("4. Traíra");
                System.out.print("Escolha o tipo: ");
                int tipoPeixe = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nome: ");
                nome = scanner.nextLine();
                System.out.print("Idade: ");
                idade = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("Tipo de Água (Doce/Salgada): ");
                tipoAgua = scanner.nextLine();

                switch (tipoPeixe) {
                    case 1: 
                        novoAnimal = new Cavala(nome, idade, tipoAgua);
                        break;
                    case 2: 
                        novoAnimal = new PeixeMorcego(nome, idade, tipoAgua);
                        break;
                    case 3: 
                        novoAnimal = new Pirarucu(nome, idade, tipoAgua);
                        break;
                    case 4: 
                        novoAnimal = new Traira(nome, idade, tipoAgua);
                        break;
                    default: System.out.println("Tipo de peixe inválido."); return;
                }
                break; 

            case 4: 
                System.out.println("\n--- Répteis ---");
                System.out.println("1. Camaleão");
                System.out.println("2. Cobra-Coral");
                System.out.println("3. Crocodilo");
                System.out.println("4. Iguana");
                System.out.print("Escolha o tipo: ");
                int tipoReptil = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nome: ");
                nome = scanner.nextLine();
                System.out.print("Idade: ");
                idade = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("Possui Escamas? (true/false): ");
                temEscama = scanner.nextBoolean();
                scanner.nextLine();

                switch (tipoReptil) {
                    case 1: 
                        novoAnimal = new Camaleao(nome, idade, temEscama);
                        break;
                    case 2: 
                        novoAnimal = new CobraCoral(nome, idade, temEscama);
                        break;
                    case 3: 
                        novoAnimal = new Crocodilo(nome, idade, temEscama);
                        break;
                    case 4: 
                        novoAnimal = new Iguana(nome, idade, temEscama);
                        break;
                    default: System.out.println("Tipo de réptil inválido."); return;
                }
                break; 

            default:
                System.out.println("Grupo de animal inválido.");
                return; 
        }

        if (novoAnimal != null) {
            animais.add(novoAnimal);
            System.out.println(novoAnimal.getEspecie() + " '" + novoAnimal.getNome() + "' cadastrado com sucesso!");
        }
    }

    private void listarTodosAnimais() {
        System.out.println("\n--- Listando Todos os Animais ---");
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado no zoológico.");
            return;
        }

        for (Animal animal : animais) {
            System.out.println("--------------------");
            System.out.println(animal.toString()); 
            animal.emitirSom();
            animal.comer();
        }
        System.out.println("--------------------");
    }

    private void listarAnimaisCorredores() {
        System.out.println("\n--- Animais Corredores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Corredor) {
                count++;
                System.out.println(animal.toString());
                Corredor corredor = (Corredor) animal;
                corredor.correr();
                System.out.println("--------------------");
            }
        }
        if (count == 0) System.out.println("Nenhum animal corredor encontrado.");
    }

    private void listarAnimaisNadadores() {
        System.out.println("\n--- Animais Nadadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Nadador) {
                count++;
                System.out.println(animal.toString());
                Nadador nadador = (Nadador) animal;
                nadador.nadar();
                System.out.println("--------------------");
            }
        }
        if (count == 0) System.out.println("Nenhum animal nadador encontrado.");
    }

    private void listarAnimaisVoadores() {
        System.out.println("\n--- Animais Voadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Voador) {
                count++;
                System.out.println(animal.toString());
                Voador voador = (Voador) animal;
                voador.voar();
                System.out.println("--------------------");
            }
        }
        if (count == 0) System.out.println("Nenhum animal voador encontrado.");
    }

    private void listarAnimaisPredadores() {
        System.out.println("\n--- Animais Predadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Predador) {
                count++;
                System.out.println(animal.toString());
                Predador predador = (Predador) animal;
                predador.cacar();
                System.out.println("--------------------");
            }
        }
        if (count == 0) System.out.println("Nenhum animal predador encontrado.");
    }

    private void exibirTotalAnimais() {
        System.out.println("\nTotal de animais criados no sistema: " + Animal.getTotalAnimais());
    }
}