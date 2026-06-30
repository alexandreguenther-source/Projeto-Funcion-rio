package Empresa;

public class Gerente extends Funcionario{
    private double bonusGerencia;

    public Gerente(String nome, double salarioBase, double bonusGerencia){
        super(nome,salarioBase);
        this.bonusGerencia = bonusGerencia;
    }
    @Override
    public double calcularSalario(){
        return getSalarioBase() + bonusGerencia;
    }
    public double getBonusGerencia() {
        return bonusGerencia;
    }
    
    
}
