package gestaoBanco;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();
        int numeroConta = 101;

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Criar Conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir");
            System.out.println("5. Listar Contas");
            System.out.println("6. Calcular Tributos");
            System.out.println("7. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    sc.nextLine();
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();

                    System.out.println("1 - Conta Corrente");
                    System.out.println("2 - Conta Poupança");
                    int tipo = sc.nextInt();

                    Conta novaConta;

                    if (tipo == 1) {
                        novaConta = new ContaCorrente(numeroConta, nome);
                    } else {
                        novaConta = new ContaPoupanca(numeroConta, nome);
                    }

                    contas.add(novaConta);
                    System.out.println("Conta criada! Número: " + numeroConta);
                    numeroConta++;
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    int numDep = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorDep = sc.nextDouble();

                    Conta contaDep = buscarConta(contas, numDep);
                    if (contaDep != null) {
                        contaDep.depositar(valorDep);
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    int numSaque = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorSaque = sc.nextDouble();

                    Conta contaSaque = buscarConta(contas, numSaque);
                    if (contaSaque != null) {
                        contaSaque.sacar(valorSaque);
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Conta origem: ");
                    int origem = sc.nextInt();
                    System.out.print("Conta destino: ");
                    int destino = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorTransf = sc.nextDouble();

                    Conta cOrigem = buscarConta(contas, origem);
                    Conta cDestino = buscarConta(contas, destino);

                    if (cOrigem != null && cDestino != null) {
                        cOrigem.transferir(cDestino, valorTransf);
                    } else {
                        System.out.println("Conta inválida.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Lista de Contas ---");
                    for (Conta c : contas) {
                        String tipoConta = (c instanceof ContaCorrente) ? "Corrente" : "Poupança";
                        System.out.println("Número: " + c.getNumero()
                                + " | Cliente: " + c.getCliente()
                                + " | Saldo: R$ " + c.getSaldo()
                                + " | Tipo: " + tipoConta);
                    }
                    break;

                case 6:
                    double totalTributos = 0;

                    for (Conta c : contas) {
                        if (c instanceof Tributavel) {
                            totalTributos += ((Tributavel) c).calculaTributos();
                        }
                    }

                    System.out.println("Total de tributos: R$ " + totalTributos);
                    break;

                case 7:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 7);

        sc.close();
    }

    public static Conta buscarConta(ArrayList<Conta> contas, int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }
}