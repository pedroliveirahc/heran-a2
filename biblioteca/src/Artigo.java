
class Artigo extends Publicacao {

    private String resumo;

    public Artigo(String titulo, String data, String resumo) {
        super(titulo, data);
        this.resumo = resumo;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    @Override
    public double calcularMulta(int renovacoes) {
        if (renovacoes > 3) {
            return (renovacoes - 3) * 2.50;
        }
        return 0;
    }
}
