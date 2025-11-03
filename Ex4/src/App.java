public class App {
    public static void main(String[] args) {

        Circulo circulo = new Circulo(5);
        circulo.calcularArea();
        circulo.calcularPerimetro();

        Retangulo retangulo = new Retangulo(4, 6);
        retangulo.calcularArea();
        retangulo.calcularPerimetro();

        Triangulo triangulo = new Triangulo(4, 5, 3, 4, 5);
        triangulo.calcularArea();
        triangulo.calcularPerimetro();
        
    }
}
