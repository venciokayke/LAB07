public class Livro extends Produto{
    private String autor;
    private String isbn;

    public Livro(String autor, String isbn, String codigoBarras, String nome, double preco) {
        super(codigoBarras, nome, preco);
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Nome:" + getNome());
        System.out.println("Preco" + getPreco());
        System.out.println("Codigo" + getCodigoBarras());
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
    }
}
