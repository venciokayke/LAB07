public class Retangulo extends FiguraGeometrica{

    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    double calcularArea() {
        System.out.println("Area: " + (largura * altura));
        return largura * altura;
    }

    @Override
    double calcularPerimetro() {
        System.out.println("Perimetro: " + 2 * (largura + altura));
        return 2 * (largura + altura);
    }

}
