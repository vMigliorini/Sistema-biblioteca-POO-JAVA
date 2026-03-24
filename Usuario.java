import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private int id;
    private List<Livro> historico_emprestimo = new ArrayList<>();

    public Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }


    public void emprestarLivro(Livro livro) {

        boolean emprestimo_efetuado = false;


        emprestimo_efetuado = livro.emprestar();

        if (emprestimo_efetuado) {
            this.historico_emprestimo.add(livro);
            System.out.printf("Livro: '%s' emprestado com sucesso!", livro.getTitulo());

        } else {
            System.out.printf("Livro '%s' não está disponível para empréstimo", livro.getTitulo());

        }

    }

    public void devolverLivro(Livro livro) {
        boolean devolucao_efetuada = false;

        if (!this.historico_emprestimo.contains(livro)) {
            System.out.printf("Erro: você não está com '%s' emprestado", livro.getTitulo());
            return;
        }


        devolucao_efetuada = livro.devolver();

        if (devolucao_efetuada) {
            System.out.printf("Livro: %s devolvido com sucesso!\n", livro.getTitulo());
            this.historico_emprestimo.remove(livro);
        } else {
            System.out.printf("Falha ao devolver %s", livro.getTitulo());
        }


    }
}
