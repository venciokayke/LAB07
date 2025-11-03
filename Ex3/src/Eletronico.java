public class Eletronico extends Produto{
    private String marca;
    private String voltagem;

    public Eletronico(String marca, String voltagem, String codigoBarras, String nome, double preco) {
        super(codigoBarras, nome, preco);
        this.marca = marca;
        this.voltagem = voltagem;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(String voltagem) {
        this.voltagem = voltagem;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Nome:" + getNome());
        System.out.println("Preco" + getPreco());
        System.out.println("Codigo" + getCodigoBarras());
        System.out.println("Marca: " + marca);
        System.out.println("Voltagem: " + voltagem);
    }
}
