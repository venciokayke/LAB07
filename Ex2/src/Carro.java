public class Carro extends Veiculo{
    private String numPortas;
    private String combustivel;

    public Carro(String marca, String modelo, String ano, double valorDiaria, String numPortas, String combustivel) {
        super(marca, modelo, ano, valorDiaria);
        this.numPortas = numPortas;
        this.combustivel = combustivel;
    }

    public String getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(String numPortas) {
        this.numPortas = numPortas;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }
}
