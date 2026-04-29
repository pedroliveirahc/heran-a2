
import java.util.ArrayList;

abstract class Publicacao {

    private String titulo;
    private String dataPublicacao;
    private ArrayList<Autor> autores;
    private ArrayList<Publicacao> referencias;
    private boolean emprestada;

    public Publicacao(String titulo, String dataPublicacao) {
        this.titulo = titulo;
        this.dataPublicacao = dataPublicacao;
        this.autores = new ArrayList<>();
        this.referencias = new ArrayList<>();
        this.emprestada = false;
    }

    public abstract double calcularMulta(int renovacoes);

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(String dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public boolean isEmprestada() {
        return emprestada;
    }

    public void setEmprestada(boolean emprestada) {
        this.emprestada = emprestada;
    }

    public ArrayList<Autor> getAutores() {
        return autores;
    }

    public ArrayList<Publicacao> getReferencias() {
        return referencias;
    }

    public void adicionarAutor(Autor a) {
        this.autores.add(a);
    }

    public void adicionarReferencia(Publicacao p) {
        this.referencias.add(p);
    }
}
