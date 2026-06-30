package Empresa;

import java.util.ArrayList;

public class Departamento {
    private String nome;
    private ArrayList<Funcionario>funcionarios;

    public Departamento(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
    }
    public void adicionarFuncionario(Funcionario f){
        funcionarios.add(f);
    }
    public void listarFuncionarios(){
        for(Funcionario f : funcionarios){
            System.out.println("Funcionário: "+f.getNome()+" _ Salário: "+f.calcularSalario());
        }
    }

    
}
