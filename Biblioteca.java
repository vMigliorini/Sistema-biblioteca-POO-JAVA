import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Livro> livros = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {

        for (Livro l : livros) {
            if (l.getTitulo().equals(titulo)) {
                System.out.println("Livro já existe");
                return;
            }
        }
        Livro livro = new Livro(titulo, autor, ano);
        livros.add(livro);

    }

    public void cadastrarUsuarios(String nome, int id) {

        Usuario usuario = new Usuario(nome, id);
        usuarios.add(usuario);

    }

    public void procurarLivros(String nome_livro) {
        for (Livro l : livros) {
            if (l.getTitulo().equals(nome_livro) && l.isDisponivel()) {
                System.out.printf("O livro '%s' está disponível", nome_livro);
                return;
            } else if (l.getTitulo().equals(nome_livro) && !l.isDisponivel()) {
                System.out.printf("O livro '%s' está emprestado", nome_livro);
                return;
            }
        }
        System.out.print("Não temos esse livro ainda");
    }

    public void listarDisponiveis() {
        for (Livro l : livros) {
            if (l.isDisponivel()) {
                System.out.println(l.getTitulo());
            }
        }
    }
}
