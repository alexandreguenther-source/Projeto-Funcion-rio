package Empresa;

public class Main {
    public static void main(String[] args) {

        Desenvolvedor dev = new Desenvolvedor("Carlos", 5000, "java");
        Gerente gerente = new Gerente("Marina",8000,2000);
        Departamento depTi = new Departamento("Ti");

        depTi.adicionarFuncionario(dev);
        depTi.adicionarFuncionario(gerente);
            System.out.println();
            System.out.println("============EMPRES SUSS HAUS==========");
            System.out.println();

        System.out.println("Funcionários do departamento de TI");
        depTi.listarFuncionarios();

        Projeto projeto = new Projeto("Sistema de Vendas");
        projeto.adicionarTarefa(new Tarefa("Analizar Requisitos"));
        projeto.adicionarTarefa(new Tarefa("Implementar Funcionalidades"));
        projeto.adicionarTarefa(new Tarefa("Testar Sistema"));

        System.out.println("\nTarefas do projeto:");
        projeto.listarTarefas();

    }
    
}
