package dio.conta;

import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira o número da conta: ");
        int conta = sc.nextInt();
        sc.nextLine();
        System.out.print("Insira o número da agência: ");
        String agencia = sc.nextLine();
        System.out.print("Insira o nome do cliente: ");
        String cliente = sc.nextLine();
        System.out.print("Insira o saldo inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine();

        System.out.printf("Olá %s, " +
                "obrigado por criar uma conta em nosso banco, " +
                "sua agência é %s, " +
                "conta %d e " +
                "seu saldo %.2f já está disponível para saque.", cliente, agencia, conta, saldo);

        sc.close();
    }
}
