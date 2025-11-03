public class Moto extends Veiculo{
    private String cilindrada;
    private String tipoPartida;
    
    public Moto(String marca, String modelo, String ano, double valorDiaria, String cilindrada, String tipoPartida) {
        super(marca, modelo, ano, valorDiaria);
        this.cilindrada = cilindrada;
        this.tipoPartida = tipoPartida;
    }

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getTipoPartida() {
        return tipoPartida;
    }

    public void setTipoPartida(String tipoPartida) {
        this.tipoPartida = tipoPartida;
    }
}
