import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String operacao;

        ClienteEspecial clienteEspecial = new ClienteEspecial();
        Scanner teclado = new Scanner(System.in);

        System.out.println("O saldo atual da sua conta é de: "+clienteEspecial.getSaldo());


        System.out.print("O que deseja fazer:\n* Adicionar Saldo;\n* Sacar Saldo;\n:  ");
        operacao = teclado.nextLine();

        if (operacao.equals("Adicionar saldo") || operacao.equals("Adicionar Saldo")){
            double valor;
            System.out.print("Digite um valor para ser adicionado: ");
            valor = teclado.nextDouble();
            clienteEspecial.depositar(valor);
            System.out.println("O saldo atual da sua conta é de: "+clienteEspecial.getSaldo());
        } else if(operacao.equals("sacar saldo") || operacao.equals("Sacar Saldo")){
            double valor;
            System.out.print("Digite o valor para ser sacado: ");
            valor = teclado.nextDouble();
            clienteEspecial.sacar(valor);
            System.out.println("O saldo atual da sua conta é de: "+clienteEspecial.getSaldo());
        } else{
            System.out.println("Operação Inválida!");
        }
    }
}