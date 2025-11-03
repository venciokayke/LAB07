public class App {
    public static void main(String[] args){
        Funcionario funcionario = new Funcionario("Kayke", "999.999.999-99", 1300.00);
        Desenvolvedor dev = new Desenvolvedor("Kayke", "999.999.999-99", 1300.00, "Java", 150, 3);
        Gerente gerente = new Gerente("JOrge", "999.999.999-99", 1400.00, "ADM", 3.5);

        funcionario.calcularSalarioTotal();
        dev.calcularSalarioTotal();
        gerente.calcularSalarioTotal();
    }
}
