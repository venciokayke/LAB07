public class Circulo extends FiguraGeometrica {
   private double raio;

   public Circulo(double raio) {
    this.raio = raio;
   }

   public double getRaio() {
    return raio;
   }

   public void setRaio(double raio) {
    this.raio = raio;
   }

    @Override
    double calcularArea() {
        System.out.println("Area: " + Math.PI * Math.pow(raio, 2));
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    double calcularPerimetro() {
        System.out.println("Perimetro: " + 2 * Math.PI * raio);
        return 2 * Math.PI * raio;
    }
}
