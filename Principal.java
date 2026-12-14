
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Criacao dos tres objetos
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        Livro livro3 = new Livro();

        // Cadastro dos livros
        System.out.println("===== CADASTRO DE LIVROS =====");

        System.out.println("\nLivro 1");

        System.out.print("Titulo: ");
        livro1.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro1.autor = entrada.nextLine();

        System.out.print("Ano de publicacao: ");
        livro1.ano = entrada.nextInt();

        System.out.print("Quantidade de exemplares: ");
        livro1.quantidade = entrada.nextInt();

        entrada.nextLine();

        System.out.println("\nLivro 2");

        System.out.print("Titulo: ");
        livro2.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro2.autor = entrada.nextLine();

        System.out.print("Ano de publicacao: ");
        livro2.ano = entrada.nextInt();

        System.out.print("Quantidade de exemplares: ");
        livro2.quantidade = entrada.nextInt();

        entrada.nextLine();

        System.out.println("\nLivro 3");

        System.out.print("Titulo: ");
        livro3.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro3.autor = entrada.nextLine();

        System.out.print("Ano de publicacao: ");
        livro3.ano = entrada.nextInt();

        System.out.print("Quantidade de exemplares: ");
        livro3.quantidade = entrada.nextInt();

        // Variavel para controlar o menu
        int opcao = -1;

        // Menu principal
        while (opcao != 0) {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Consultar livros");
            System.out.println("2 - Registrar emprestimo");
            System.out.println("3 - Registrar devolucao");
            System.out.println("4 - Consultar disponibilidade");
            System.out.println("5 - Consultar total de exemplares");
            System.out.println("6 - Verificar poucos exemplares");
            System.out.println("0 - Encerrar");

            System.out.print("\nEscolha uma opcao: ");
            opcao = entrada.nextInt();

            // Consultar livros
            if (opcao == 1) {

                System.out.println("\n===== CONSULTA DE LIVROS =====");

                livro1.consultarLivro();
                livro2.consultarLivro();
                livro3.consultarLivro();

            }

            // Registrar emprestimo
            else if (opcao == 2) {

                System.out.println("\nSelecione o livro:");
                System.out.println("1 - " + livro1.titulo);
                System.out.println("2 - " + livro2.titulo);
                System.out.println("3 - " + livro3.titulo);

                System.out.print("Opcao: ");
                int escolha = entrada.nextInt();

                System.out.print("Quantidade para emprestimo: ");
                int quantidade = entrada.nextInt();

                if (escolha == 1) {

                    livro1.emprestar(quantidade);

                } else if (escolha == 2) {

                    livro2.emprestar(quantidade);

                } else if (escolha == 3) {

                    livro3.emprestar(quantidade);

                } else {

                    System.out.println("Livro invalido!");

                }

            }

            // Registrar devolucao
            else if (opcao == 3) {

                System.out.println("\nSelecione o livro:");
                System.out.println("1 - " + livro1.titulo);
                System.out.println("2 - " + livro2.titulo);
                System.out.println("3 - " + livro3.titulo);

                System.out.print("Opcao: ");
                int escolha = entrada.nextInt();

                System.out.print("Quantidade para devolucao: ");
                int quantidade = entrada.nextInt();

                if (escolha == 1) {

                    livro1.devolver(quantidade);

                } else if (escolha == 2) {

                    livro2.devolver(quantidade);

                } else if (escolha == 3) {

                    livro3.devolver(quantidade);

                } else {

                    System.out.println("Livro invalido!");

                }

            }

            // Consultar disponibilidade
            else if (opcao == 4) {

                System.out.println("\nSelecione o livro:");
                System.out.println("1 - " + livro1.titulo);
                System.out.println("2 - " + livro2.titulo);
                System.out.println("3 - " + livro3.titulo);

                System.out.print("Opcao: ");
                int escolha = entrada.nextInt();

                if (escolha == 1) {

                    if (livro1.verificarDisponibilidade()) {
                        System.out.println("Existem exemplares disponiveis!");
                    } else {
                        System.out.println("Livro indisponivel!");
                    }

                } else if (escolha == 2) {

                    if (livro2.verificarDisponibilidade()) {
                        System.out.println("Existem exemplares disponiveis!");
                    } else {
                        System.out.println("Livro indisponivel!");
                    }

                } else if (escolha == 3) {

                    if (livro3.verificarDisponibilidade()) {
                        System.out.println("Existem exemplares disponiveis!");
                    } else {
                        System.out.println("Livro indisponivel!");
                    }

                } else {

                    System.out.println("Livro invalido!");

                }

            }

            // Consultar total de exemplares
            else if (opcao == 5) {

                int total = livro1.consultarQuantidade()
                        + livro2.consultarQuantidade()
                        + livro3.consultarQuantidade();

                System.out.println("\nTotal de exemplares disponiveis: " + total);

            }

            // Desafio adicional
            else if (opcao == 6) {

                System.out.println("\n===== ALERTA DE ESTOQUE =====");

                if (livro1.verificarPoucosExemplares()) {
                    System.out.println(livro1.titulo + ": poucos exemplares!");
                }

                if (livro2.verificarPoucosExemplares()) {
                    System.out.println(livro2.titulo + ": poucos exemplares!");
                }

                if (livro3.verificarPoucosExemplares()) {
                    System.out.println(livro3.titulo + ": poucos exemplares!");
                }

                if (!livro1.verificarPoucosExemplares()
                        && !livro2.verificarPoucosExemplares()
                        && !livro3.verificarPoucosExemplares()) {

                    System.out.println("Todos os livros possuem quantidade suficiente.");

                }

            }

            else if (opcao == 0) {

                System.out.println("\nSistema encerrado. Obrigado!");

            }

            else {

                System.out.println("\nOpcao invalida! Tente novamente.");

            }

        }

        entrada.close();

    }

}
