public abstract class Conta implements IConta {
    private static final int AGENCIA_PADRAO = 1;

    private static int SEQUENCIAL = 1;

    protected int agencia;

    protected int numero;

    protected double saldo;

    public Cliente cliente;

    public Conta(Cliente cliente){
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    public void sacar(double valor){
        this.saldo -= valor;
    }

    public void depositar(double valor){
        this.saldo += valor;
    }

    public void transferir(Conta contaDestino, double valor){
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    public int getAgencia(){
        return this.agencia;
    }

    public int getNumero(){
        return this.numero;
    }

    public double getSaldo(){
        return this.saldo;
    }

    protected void imprimirInfosComuns(){
        System.out.println(String.format( "Titular: %s", this.cliente.getNome()));
        System.out.println(String.format( "Agencia: %d", this.agencia));
        System.out.println(String.format( "Número: %d", this.numero));
        System.out.println(String.format( "Saldo: %.2f", this.saldo));
    }
}
