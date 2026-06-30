import Industria.Departamento;
import Industria.Desenvolvedor;
import Industria.Gerente;

public class Main {
    public static void main(String[] args) {
        Gerente ge = new Gerente("Alexandre",5000,2000);

        
        Desenvolvedor dev = new Desenvolvedor("Rafael",5000,"Java");
        Departamento dp = new Departamento("TI");

        dp.adicionarFuncionario(dev);
        dp.adicionarFuncionario(ge);

        System.out.println("Funiconários do Departamento de TI");
        System.out.println();
        System.out.println();
        dp.listarFuncionarios();
        System.out.println();
        System.out.println();
        Projeto projeto = new Projeto("Sistema de Vendas");
         
    }
    
    
}
