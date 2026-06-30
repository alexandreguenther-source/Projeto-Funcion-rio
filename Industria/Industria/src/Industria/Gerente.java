package Industria;

public class Gerente extends Funcionario{
    private double bonusGerencia;

    public Gerente(String nome, double salarioBase, double bonusGerencia) {
        super(nome, salarioBase);
        this.bonusGerencia = bonusGerencia;
    }
    public double calcularSario(){
        return getSalarioBase() + bonusGerencia;
    }
    

    
}
