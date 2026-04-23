package gestaoBanco;

public class ContaCorrente extends Conta implements Tributavel {

	    public ContaCorrente(int numero, String cliente) {
	        super(numero, cliente);
	    }

	    @Override
	    public boolean sacar(double valor) {
	        double taxa = valor * 0.05;
	        double total = valor + taxa;

	        if (saldo >= total) {
	            saldo -= total;
	            System.out.println("Saque realizado com taxa de 5%.");
	            return true;
	        } else {
	            System.out.println("Saldo insuficiente!");
	            return false;
	        }
	    }

	    @Override
	    public double calculaTributos() {
	        return saldo * 0.01;
	    }
	}
