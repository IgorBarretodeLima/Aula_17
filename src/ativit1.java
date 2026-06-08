import java.util.Scanner;

public class ativit1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String[] nomes = new String[10];
        int[] idades = new int[10];
        String[] cursos = new String[10];
        int totalAlunos = 0;

        int opcao = 0;


        do {
            System.out.println("\n---  SISTEMA DE CADASTRO DE ALUNOS  ---");
            System.out.println("1  Cadastrar Aluno");
            System.out.println("2  Listar Alunos");
            System.out.println("3  Buscar Aluno (por Nome)");
            System.out.println("4  Remover Aluno");
            System.out.println("5  Sair do Sistema");

            System.out.print("Escolha uma opção: ");


            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("\n ERRO: Opção inválida! Digite um número de 1 a 5.");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n---  CADASTRAR NOVO ALUNO ---");


                    if (totalAlunos >= 10) {
                        System.out.println(" ERRO: O sistema atingiu o limite máximo de 10 alunos.");
                        break;
                    }


                    String nome;
                    while (true) {
                        System.out.print("Nome do Aluno: ");
                        nome = scanner.nextLine().trim();

                        if (nome.isEmpty()) {
                            System.out.println("️ ERRO: O nome do aluno não pode ficar vazio. Tente novamente.");
                        } else {
                            break;
                        }
                    }

                    // Captura da Idade
                    System.out.print("Idade do Aluno: ");
                    int idade = 0;
                    if (scanner.hasNextInt()) {
                        idade = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println("️ Idade inválida inserida. Definida como 0 por padrão.");
                        scanner.nextLine();
                    }


                    System.out.print("Curso do Aluno: ");
                    String curso = scanner.nextLine().trim();
                    if (curso.isEmpty()) {
                        curso = "Não Informado";
                    }


                    nomes[totalAlunos] = nome;
                    idades[totalAlunos] = idade;
                    cursos[totalAlunos] = curso;

                    totalAlunos++;
                    System.out.println(" Aluno cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\n---  LISTA DE ALUNOS CADASTRADOS ---");


                    if (totalAlunos == 0) {
                        System.out.println("️ Aviso: Nenhum aluno cadastrado no sistema até o momento.");
                    } else {
                        for (int i = 0; i < totalAlunos; i++) {
                            System.out.println("\nAluno " + (i + 1));
                            System.out.println("Nome: " + nomes[i]);
                            System.out.println("Idade: " + idades[i]);
                            System.out.println("Curso: " + cursos[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n---  BUSCAR ALUNO PELO NOME ---");
                    if (totalAlunos == 0) {
                        System.out.println("️ Aviso: O sistema está vazio. Não há o que buscar.");
                        break;
                    }

                    System.out.print("Digite o nome completo ou parte do nome para buscar: ");
                    String nomeBusca = scanner.nextLine().trim();
                    boolean encontrado = false;

                    for (int i = 0; i < totalAlunos; i++) {
                        if (nomes[i].toLowerCase().contains(nomeBusca.toLowerCase())) {
                            System.out.println("\n Aluno encontrado!");
                            System.out.println("Nome: " + nomes[i]);
                            System.out.println("Idade: " + idades[i]);
                            System.out.println("Curso: " + cursos[i]);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println(" Aluno não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\n---  REMOVER ALUNO ---");
                    if (totalAlunos == 0) {
                        System.out.println("️ Aviso: O sistema está vazio. Não há alunos para remover.");
                        break;
                    }

                    System.out.print("Digite o nome exato do aluno que deseja remover: ");
                    String nomeRemover = scanner.nextLine().trim();
                    int indiceEncontrado = -1;

                    for (int i = 0; i < totalAlunos; i++) {
                        if (nomes[i].equalsIgnoreCase(nomeRemover)) {
                            indiceEncontrado = i;
                            break;
                        }
                    }

                    if (indiceEncontrado != -1) {
                        System.out.print(" Tem certeza que deseja remover o(a) aluno(a) '" + nomes[indiceEncontrado] + "'? (S/N): ");
                        String confirmacao = scanner.nextLine().trim();

                        if (confirmacao.equalsIgnoreCase("S")) {
                            for (int i = indiceEncontrado; i < totalAlunos - 1; i++) {
                                nomes[i] = nomes[i + 1];
                                idades[i] = idades[i + 1];
                                cursos[i] = cursos[i + 1];
                            }

                            nomes[totalAlunos - 1] = null;
                            idades[totalAlunos - 1] = 0;
                            cursos[totalAlunos - 1] = null;

                            totalAlunos--;
                            System.out.println(" Aluno removido com sucesso.");
                        } else {
                            System.out.println(" Operação de remoção cancelada pelo usuário.");
                        }
                    } else {
                        System.out.println(" Aluno não encontrado para remoção.");
                    }
                    break;

                case 5:
                    System.out.println("\n Sistema encerrado com sucesso. Até logo!");
                    break;

                default:
                    System.out.println("\n️ ERRO: Opção inválida! Escolha um número de 1 a 5.");
                    break;
            }

        } while (opcao != 5);

        scanner.close();
    }
}