import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;

    private List<Conta> contas = new ArrayList<>();

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void adicionarContas(Conta conta){
        this.contas.add(conta);
    }

    public void removerContas(Conta conta){
        this.contas.remove(conta);
    }

    public void imprimirClientes(){
        System.out.println(String.format("=== Cliente do Banco %s ===", this.getNome()));
        for(Conta conta : contas){
            System.out.println(String.format("Cliente: %s", conta.cliente.getNome()));
        }
    }
}
