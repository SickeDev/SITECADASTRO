import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.TreeSet;

public class CadastroParticipantes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashSet<String> participantesHash = new HashSet<>();
        TreeSet<String> participantesTree = new TreeSet<>();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== CADASTRO DE PARTICIPANTES ===");
            System.out.println("1 - Cadastrar participante");
            System.out.println("2 - Buscar participante");
            System.out.println("3 - Remover participante");
            System.out.println("4 - Listar participantes");
            System.out.println("5 - Mostrar quantidade de participantes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String entradaOpcao = scanner.nextLine().trim();

            try {
                opcao = Integer.parseInt(entradaOpcao);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número de 0 a 5.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do participante: ");
                    String nomeCadastro = normalizarNome(scanner.nextLine());

                    if (nomeCadastro.isEmpty()) {
                        System.out.println("Nome inválido! Não é possível cadastrar nome vazio.");
                    } else if (participantesHash.add(nomeCadastro)) {
                        participantesTree.add(nomeCadastro);
                        System.out.println("Nome adicionado.");
                    } else {
                        System.out.println("Duplicata; não adicionar. Participante já cadastrado.");
                    }
                    break;

                case 2:
                    System.out.print("Digite o nome do participante para buscar: ");
                    String nomeBusca = normalizarNome(scanner.nextLine());

                    if (nomeBusca.isEmpty()) {
                        System.out.println("Nome inválido! Digite um nome válido.");
                    } else if (participantesHash.contains(nomeBusca) && participantesTree.contains(nomeBusca)) {
                        System.out.println("Encontrado.");
                    } else {
                        System.out.println("Não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome do participante para remover: ");
                    String nomeRemocao = normalizarNome(scanner.nextLine());

                    if (nomeRemocao.isEmpty()) {
                        System.out.println("Nome inválido! Digite um nome válido.");
                    } else {
                        boolean removeuHash = participantesHash.remove(nomeRemocao);
                        boolean removeuTree = participantesTree.remove(nomeRemocao);

                        if (removeuHash && removeuTree) {
                            System.out.println("Removido dos dois conjuntos.");
                        } else {
                            System.out.println("Participante não encontrado.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- Participantes no HashSet ---");
                    if (participantesHash.isEmpty()) {
                        System.out.println("(Nenhum participante cadastrado)");
                    } else {
                        for (String nome : participantesHash) {
                            System.out.println("- " + nome);
                        }
                    }

                    System.out.println("\n--- Participantes no TreeSet ---");
                    if (participantesTree.isEmpty()) {
                        System.out.println("(Nenhum participante cadastrado)");
                    } else {
                        for (String nome : participantesTree) {
                            System.out.println("- " + nome);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Quantidade no HashSet: " + participantesHash.size());
                    System.out.println("Quantidade no TreeSet: " + participantesTree.size());
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha entre 0 e 5.");
                    break;
            }
        }

        scanner.close();
    }

    private static String normalizarNome(String nome) {
        if (nome == null) {
            return "";
        }
        return nome.trim().toLowerCase(Locale.ROOT);
    }
}