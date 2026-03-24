import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Main {
    static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.adicionarLivro("1984", "George Orwell", 1949);
        biblioteca.adicionarLivro("Dom Casmurro", "Machado de Assis", 1899);

        biblioteca.cadastrarUsuarios("João", 1);

        Usuario usuario = new Usuario("João", 1);

        // Criando livros manualmente (pra testar interação)
        Livro livro1 = new Livro("1984", "George Orwell", 1949);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", 1899);

        System.out.println("\n--- TESTE DE EMPRÉSTIMO ---");

        usuario.emprestarLivro(livro1); // deve funcionar
        usuario.emprestarLivro(livro1); // deve falhar (já emprestado)

        System.out.println("\n--- TESTE DE DEVOLUÇÃO ---");

        usuario.devolverLivro(livro1); // deve funcionar
        usuario.devolverLivro(livro1); // deve falhar

        System.out.println("\n--- TESTE DE BIBLIOTECA ---");

        biblioteca.procurarLivros("1984");
        System.out.println();

        biblioteca.listarDisponiveis();

    }
}