public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;


    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public int getAno() {
        return ano;
    }

    public String getAutor() {
        return autor;
    }

    public boolean emprestar() {

        if (this.disponivel) {

            this.disponivel = false;
            return true;

        } else {
            return false;
        }

    }

    public boolean devolver() {

        if (!this.disponivel) {
            this.disponivel = true;
            return true;

        } else {
            return false;

        }


    }
}
