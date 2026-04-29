
class Emprestimo {

    private Publicacao pub;
    private Usuario user;
    private int renovacoes;

    public Emprestimo(Publicacao pub, Usuario user) {
        this.pub = pub;
        this.user = user;
        this.renovacoes = 0;
        pub.setEmprestada(true);
    }

    public void renovar() {
        this.renovacoes++;
    }

    public double devolver() {
        pub.setEmprestada(false);
        if (!(user instanceof UsuarioEspecial)) {
            user.setTemEmprestimo(false);
        }
        return pub.calcularMulta(renovacoes);
    }

    public int getRenovacoes() {
        return renovacoes;
    }

    public Publicacao getPub() {
        return pub;
    }

    public Usuario getUser() {
        return user;
    }
}
