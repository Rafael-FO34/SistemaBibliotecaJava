
public class Livro {

    String titulo;
    String autor;
    int ano;
    int quantidade;

    // Metodo para consultar os dados do livro
    public void consultarLivro() {

        System.out.println("\nTitulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de publicacao: " + ano);
        System.out.println("Exemplares disponiveis: " + quantidade);

    }

    // Metodo para registrar emprestimo
    public void emprestar(int quantidadeEmprestar) {

        if (quantidadeEmprestar <= 0) {

            System.out.println("Erro: informe uma quantidade maior que zero.");

        } else if (quantidadeEmprestar > quantidade) {

            System.out.println("Erro: nao existem exemplares suficientes.");

        } else {

            quantidade -= quantidadeEmprestar;

            System.out.println("Emprestimo realizado com sucesso!");

        }

    }

    // Metodo para registrar devolucao
    public void devolver(int quantidadeDevolver) {

        if (quantidadeDevolver <= 0) {

            System.out.println("Erro: informe uma quantidade maior que zero.");

        } else {

            quantidade += quantidadeDevolver;

            System.out.println("Devolucao realizada com sucesso!");

        }

    }

    // Metodo que verifica se existem livros disponiveis
    public boolean verificarDisponibilidade() {

        return quantidade > 0;

    }

    // Metodo que retorna a quantidade disponivel
    public int consultarQuantidade() {

        return quantidade;

    }

    // Metodo adicional para verificar poucos exemplares
    public boolean verificarPoucosExemplares() {

        return quantidade < 2;

    }

}
