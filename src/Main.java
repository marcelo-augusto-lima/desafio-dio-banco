public class Main {
    public static void main(String[] args){
        Cliente marcelo = new Cliente();
        marcelo.setNome("Marcelo");

        Conta cc = new ContaCorrente(marcelo);
        cc.depositar(100);

        Conta cp = new ContaPoupanca(marcelo);

        cc.transferir(cp, 100);

        cc.imprimirExtrato();
        cp.imprimirExtrato();

        Banco santander = new Banco();

        santander.setNome("Santander");

        santander.adicionarContas(cc);
        santander.adicionarContas(cp);
        santander.removerContas(cc);

        santander.imprimirClientes();
    }
}
