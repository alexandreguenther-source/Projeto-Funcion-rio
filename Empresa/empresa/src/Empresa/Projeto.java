package Empresa;

import java.util.ArrayList;

public class Projeto {
    private String nomeProjeto;
    private ArrayList<Tarefa>tarefas;
    public Projeto(String nomeProjeto) {
        this.nomeProjeto = nomeProjeto;
        this.tarefas = new ArrayList<>();
    }
    public void adicionarTarefa(Tarefa t){
        tarefas.add(t);
    }
    public void listarTarefas(){
        for(Tarefa t : tarefas){
            System.out.println("Tarefa: "+t.getDescricao());

        }
    }

    
    
}
