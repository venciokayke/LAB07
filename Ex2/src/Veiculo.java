public class Veiculo {
    private String marca;
    private String modelo;
    private String ano;
    private double valorDiaria;

    public Veiculo(String marca, String modelo, String ano, double valorDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorDiaria = valorDiaria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public double calcularCustoLocacao(int dias){
        System.out.println("Valor total aluguel: " + getValorDiaria() * dias);
        return getValorDiaria() * dias;
    }
}
