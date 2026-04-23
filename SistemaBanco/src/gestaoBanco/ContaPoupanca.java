package gestaoBanco;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, String cliente) {
        super(numero, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque realizado sem taxa.");
            return true;
        } else {
            System.out.println("Saldo insuficiente!");
            return false;
        }
    }
}