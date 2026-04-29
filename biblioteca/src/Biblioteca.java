
import java.util.ArrayList;

class Biblioteca {

    private String nome;
    private String endereco;
    private ArrayList<Publicacao> acervo;

    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.acervo = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void adicionarPublicacao(Publicacao p) {
        this.acervo.add(p);
    }

    public Emprestimo realizarEmprestimo(Publicacao p, Usuario u) {
        if (p.isEmprestada()) {
            return null;
        }

        if (!(u instanceof UsuarioEspecial) && u.isTemEmprestimo()) {
            return null;
        }

        u.setTemEmprestimo(true);
        return new Emprestimo(p, u);
    }
}
