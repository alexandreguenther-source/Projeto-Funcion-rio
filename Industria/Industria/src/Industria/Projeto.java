package Industria;

import java.util.ArrayList;

public class Projeto {
private String nomeProjeto;
private ArrayList<Tarefa>tarefas;

public Projeto(String nomeProjeto) {
    this.nomeProjeto = nomeProjeto;
    this.tarefas = new ArrayList<>();
}
 public void adicionarTarefa(String descricao, int horasEstimadas) {
        tarefas.add(new Tarefa(descricao, horasEstimadas));
    }
public void listarTarefas() {
        System.out.println("Projeto: " + nomeProjeto);
        for (Tarefa t : tarefas) {
            System.out.println("Tarefa: " + t.getDescricao() + " (" + t.getHorasEstimadas() + "h)");
        }
    }
class Tarefa{
    private String descricao;
    private int horasEstimadas;

    public String getDescricao() {
        return descricao;
    }
    public int getHorasEstimadas() {
        return horasEstimadas;
    }
    

}


        
        
    }
    
    

