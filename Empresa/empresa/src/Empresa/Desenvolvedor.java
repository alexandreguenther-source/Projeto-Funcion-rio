package Empresa;

public class Desenvolvedor extends Funcionario{
    private String tecnologiaPrincipal;

    public Desenvolvedor(String nome, double salarioBase, String tecnologiaPrincipar){
        super(nome, salarioBase);
        this.tecnologiaPrincipal = tecnologiaPrincipal;
    }
    @Override
    public double calcularSalario(){
        return getSalarioBase() * 1.15;
    }
    public String getTecnologiaPrincipal() {
        return tecnologiaPrincipal;
    }
    
    
}
