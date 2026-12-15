package ProjetoArena;

import java.util.Scanner;

public class SistemaRPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Arena arena = new Arena();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== ARENA RPG ===");
            System.out.println("\n=== MENU INICIAL ===");
            System.out.println("1 - Cadastrar | 2 - Listar | 3 - Buscar | 4 - Atacar | 5 - Relatório | 0 - Sair");
            System.out.println("\nEscolha uma das opções: ");

            while (!sc.hasNextInt()) {
                System.out.println("\nDigite apenas um número válido!");
                sc.nextLine();
            }
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                String classe = "";
                while (true) {
                    System.out.println("\nEscolha uma Classe ( Guerreiro, Arqueiro ou Mago ): ");
                    classe = sc.nextLine();
                    if (classe.equals("Guerreiro") || classe.equals("Arqueiro") || classe.equals("Mago")) {
                        break;
                    }
                    System.out.println(
                            "\nClasse inválida! ---> Observe se digitou corforme exemplo acima e tente outra vez.");
                }

                String nome = "";
                while (true) {
                    System.out.println("\nDê um nome ao seu personagem: ");
                    nome = sc.nextLine();
                    if (nome.equals("")) {
                        System.out.println("\nNome não pode ser vazio.");
                        continue;
                    }
                    if (arena.buscar(nome) != -1) {
                        System.out.println("\nNome já cadastrado na arena!");
                        continue;
                    }
                    break;
                }

                int nivel = 0;
                while (true) {
                    System.out.println("\nEscolha um nível de (1 a 10): ");
                    nivel = sc.nextInt();
                    sc.nextLine();
                    if (nivel >= 1 && nivel <= 10) {
                        break;
                    }
                    System.out.println("\nNível deve ser entre 1 e 10!");
                }

                String nomeAtributo = "";
                if (classe.equals("Guerreiro")) {
                    nomeAtributo = "Força";
                } else if (classe.equals("Arqueiro")) {
                    nomeAtributo = "Precisão";
                } else if (classe.equals("Mago")) {
                    nomeAtributo = "Poder Mágico";
                }

                int atributo = 0;
                while (true) {
                    System.out.println("\nEscolha o valor do atributo " + nomeAtributo + " de (1 a 10): ");
                    atributo = sc.nextInt();
                    sc.nextLine();
                    if (atributo >= 1 && atributo <= 10) {
                        break;
                    }
                    System.out.println("\n" + nomeAtributo + " deve ser entre 1 e 10!");
                }

                Personagem p = null;
                if (classe.equals("Guerreiro")) {
                    p = new Guerreiro(nome, nivel, atributo);
                } else if (classe.equals("Arqueiro")) {
                    p = new Arqueiro(nome, nivel, atributo);
                } else if (classe.equals("Mago")) {
                    p = new Mago(nome, nivel, atributo);
                }

                if (arena.cadastrar(p)) {
                    System.out.println("\nPersonagem Cadastrado no lugar " + (arena.buscar(nome) + 1) + ".");
                } else {
                    System.out.println("\nA arena está lotada!");
                }

            } else if (opcao == 2) {
                arena.listar();

            } else if (opcao == 3) {
                String nome = "";
                while (true) {
                    System.out.println("\nDigite um nome para buscar: ");
                    nome = sc.nextLine();
                    if (nome.isBlank()) {
                        System.out.println("\nNome não pode estar em branco. Tente novamente.");
                        continue;
                    }
                    break;
                }

                int pos = arena.buscar(nome);
                if (pos == -1) {
                    System.out.println("\nPersonagem não foi encontrado.");
                } else {
                    System.out.println("\nEncontrado no lugar " + (pos + 1) + ".");
                }

            } else if (opcao == 4) {
                String a = "";
                while (true) {
                    System.out.println("\nEscolha o atacante: ");
                    a = sc.nextLine();
                    if (a.isBlank()) {
                        System.out.println("\nAtacante não pode ficar em branco. Tente novamente.");
                        continue;
                    }
                    break;
                }

                String b = "";
                while (true) {
                    System.out.println("\nEscolha o alvo: ");
                    b = sc.nextLine();
                    if (b.isBlank()) {
                        System.out.println("\nAlvo não pode ficar em branco. Tente novamente.");
                        continue;
                    }
                    break;
                }

                arena.atacar(a, b);

            } else if (opcao == 5) {
                arena.relatorio();

            } else if (opcao == 0) {
                System.out.println("\nSaindo...");
            } else {
                System.out.println("\nOpção inválida.");
            }
        }

        sc.close();
    }
}
