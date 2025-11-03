public class Roupa extends Produto{

    private String tamanho;
    private String material;

    public Roupa(String material, String tamanho, String codigoBarras, String nome, double preco) {
        super(codigoBarras, nome, preco);
        this.material = material;
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Nome:" + getNome());
        System.out.println("Preco" + getPreco());
        System.out.println("Codigo" + getCodigoBarras());
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Material: " + material);
    }
}
