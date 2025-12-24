public class Cliente {
    private int codigo;
    private String nome;
    protected double saldo;

    public Cliente(){

    }
    public Cliente(int codigo, String nome){}

    public void depositar(double valor){
        if (valor>0){
            saldo+=valor;
        }else if(valor > saldo){
            System.out.println("Saldo insuficiente");
        }else{
            System.out.println("Valor inválido!");
        }
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Cliente\n" +
                "codigo= " + codigo +
                "\nnome= " + nome + '\'' +
                "\nsaldo= " + saldo;
    }

    public void sacar(double valor){
        if(valor<=0){
            System.out.println("Valor inválido!");
        } else{
            saldo -= valor;
        }

    }
}
