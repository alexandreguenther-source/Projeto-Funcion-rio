package Industria;

public class Desenvolvedor extends Funcionario{
    
    private String tecnologiaPrincipal;

    public Desenvolvedor(String nome, double salarioBase,  String tecnologiaPrincipal) {
        super(nome, salarioBase);
        
        this.tecnologiaPrincipal = tecnologiaPrincipal;
    }
    public double calcularSalario(){
        return getSalarioBase() * 0.15;
    }
    
    

    
}
