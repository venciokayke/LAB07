public class App {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Cobalt", "2016", 120.00, "5", "Flex");
        Moto moto = new Moto("Triumph", "Street Triple", "2018", 300.00, "765", "Gasolina");

        carro.calcularCustoLocacao(5);
        moto.calcularCustoLocacao(27);
    }
}
