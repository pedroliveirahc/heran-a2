
class Tese extends Publicacao {

    private int paginas;
    private String resumo;
    private String dataDefesa;
    private String instituicao;

    public Tese(String titulo, String data, int paginas, String resumo, String dataDefesa, String instituicao) {
        super(titulo, data);
        this.paginas = paginas;
        this.resumo = resumo;
        this.dataDefesa = dataDefesa;
        this.instituicao = instituicao;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public String getDataDefesa() {
        return dataDefesa;
    }

    public void setDataDefesa(String dataDefesa) {
        this.dataDefesa = dataDefesa;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    @Override
    public double calcularMulta(int renovacoes) {
        if (renovacoes > 3) {
            return (renovacoes - 3) * 10.00;
        }
        return 0;
    }
}
