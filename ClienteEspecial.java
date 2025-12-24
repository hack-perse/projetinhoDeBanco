public class ClienteEspecial extends Cliente{
    private final Double limite;

    ClienteEspecial(){
        this.limite = 2000.00;
    }

    public ClienteEspecial(int codigo, String nome, double limite){
        super(codigo,nome);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor){
        if (valor<=0){
            System.out.println("Valor Inválido");
        } else if(valor > getSaldo() + limite){
            System.out.println("Saldo insuficiente");
        } else{
            saldo -= valor;
        }
    }

    @Override
    public String toString(){
        return super.toString() + "\nLimite: " + limite;
    }
}
