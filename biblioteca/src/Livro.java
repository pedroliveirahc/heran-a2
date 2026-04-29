
class Livro extends Publicacao {

    private int edicao;
    private String editora;
    private String isbn;

    public Livro(String titulo, String data, int edicao, String editora, String isbn) {
        super(titulo, data);
        this.edicao = edicao;
        this.editora = editora;
        this.isbn = isbn;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public double calcularMulta(int renovacoes) {
        if (renovacoes > 3) {
            return (renovacoes - 3) * 5.00;
        }
        return 0;
    }
}
