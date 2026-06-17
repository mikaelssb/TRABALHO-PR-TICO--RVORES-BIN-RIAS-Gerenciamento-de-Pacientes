package GerenciamentoEstrutura;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();
        
        
        arvore.inserir(new Paciente(50, "Ana", 30, "Clínica Geral", "10/06/2026"));
     
        arvore.inserir(new Paciente(30, "Beatriz", 25, "Cardiologia", "11/06/2026"));
        arvore.inserir(new Paciente(70, "Carlos", 40, "Dermatologia", "12/06/2026"));

        arvore.inserir(new Paciente(20, "Daniel", 20, "Ortopedia", "13/06/2026"));
        arvore.inserir(new Paciente(40, "Eduardo", 35, "Clínica Geral", "14/06/2026"));
        arvore.inserir(new Paciente(60, "Gabriel", 22, "Oftalmologia", "15/06/2026"));
        arvore.inserir(new Paciente(80, "Fabio", 50, "Neurologia", "17/06/2026"));
        
        arvore.inserir(new Paciente(65, "Helena", 28, "Pediatria", "16/06/2026"));

        
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n========================================");
            System.out.println("   SISTEMA DE GERENCIAMENTO DE PACIENTES");
            System.out.println("========================================");
            System.out.println("1.  Inserir paciente");
            System.out.println("2.  Buscar paciente pelo prontuario");
            System.out.println("3.  Remover paciente");
            System.out.println("4.  Exibir pacientes em ordem crescente");
            System.out.println("5.  Exibir pacientes em pre-ordem");
            System.out.println("6.  Exibir pacientes em pos-ordem");
            System.out.println("7.  Mostrar paciente com maior prontuario");
            System.out.println("8.  Mostrar paciente com menor prontuario");
            System.out.println("9.  Mostrar quantidade de pacientes");
            System.out.println("10. Mostrar altura da arvore (contando nós");
            System.out.println("11. Encerrar sistema");
            System.out.println("12. Mostrar altura da arvore (contando arestas)");

            System.out.println("========================================");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("\n--- Inserir Paciente ---");
                    System.out.print("Numero do prontuario: ");
                    int prontuario = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Especialidade medica: ");
                    String especialidade = scanner.nextLine();

                    System.out.print("Data da consulta (dd/mm/aaaa): ");
                    String data = scanner.nextLine();

                    Paciente novoPaciente = new Paciente(prontuario, nome, idade, especialidade, data);
                    arvore.inserir(novoPaciente);
                    System.out.println("Paciente inserido com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- Buscar Paciente ---");
                    System.out.print("Numero do prontuario: ");
                    int numeroBusca = scanner.nextInt();
                    scanner.nextLine();

                    Paciente encontrado = arvore.buscar(numeroBusca);
                    if (encontrado != null) {
                        System.out.println("Paciente encontrado:");
                        encontrado.exibir();
                    } else {
                        System.out.println("Paciente nao encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Remover Paciente ---");
                    System.out.print("Numero do prontuario: ");
                    int numeroRemover = scanner.nextInt();
                    scanner.nextLine();
                    arvore.remover(numeroRemover);
                    break;

                case 4:
                    System.out.println();
                    arvore.exibirEmOrdem();
                    break;

                case 5:
                    System.out.println();
                    arvore.exibirPreOrdem();
                    break;

                case 6:
                    System.out.println();
                    arvore.exibirPosOrdem();
                    break;

                case 7:
                    System.out.println();
                    arvore.mostrarMaiorProntuario();
                    break;

                case 8:
                    System.out.println();
                    arvore.mostrarMenorProntuario();
                    break;

                case 9:
                    System.out.println();
                    arvore.mostrarQuantidade();
                    break;

                case 10:
                    System.out.println();
                    arvore.mostrarAlturaPorNos();
                    break;

                case 11:
                    System.out.println("Sistema encerrado. Ate logo!");
                    break;
                    
                case 12:
                    System.out.println();
                    arvore.mostrarAlturaPorArestas();
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 11);

        scanner.close();
    }
}

