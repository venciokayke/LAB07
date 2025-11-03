
public class Desenvolvedor extends Funcionario{

    private String linguagemPrincipal;
    private double bonusPorProjeto;
    private int projetosEntregues;
    
    public Desenvolvedor(String nome, String cpf, double salarioBase, String linguagemPrincipal,
            double bonusPorProjeto, int projetosEntregues) {
        super(nome, cpf, salarioBase);
        this.linguagemPrincipal = linguagemPrincipal;
        this.bonusPorProjeto = bonusPorProjeto;
        this.projetosEntregues = projetosEntregues;
    }

    public String getLinguagemPrincipal() {
        return linguagemPrincipal;
    }

    public void setLinguagemPrincipal(String linguagemPrincipal) {
        this.linguagemPrincipal = linguagemPrincipal;
    }

    public double getBonusPorProjeto() {
        return bonusPorProjeto;
    }

    public void setBonusPorProjeto(double bonusPorProjeto) {
        this.bonusPorProjeto = bonusPorProjeto;
    }

    public int getProjetosEntregues() {
        return projetosEntregues;
    }

    public void setProjetosEntregues(int projetosEntregues) {
        this.projetosEntregues = projetosEntregues;
    }

    @Override
    public double calcularSalarioTotal() {
        return getSalarioBase() + (bonusPorProjeto * projetosEntregues);
    } 
}
