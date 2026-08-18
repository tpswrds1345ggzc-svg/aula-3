package contas;

public class ContaEstrangeira extends Conta {

     public String tipoDeConta() {
        return "Conta estrangeira";
    }
    private static final double COTACAO_DOLAR = 5.40;

    // Construtor que repassa os dados para a classe mãe (Conta)
    public ContaEstrangeira(String titular, String numero) {
        super(titular, numero);
    }

    // Ao depositar em reais, convertemos para dólares antes de guardar no saldo
    @Override
    public void depositar(double valorEmReais) {
        double valorEmDolares = valorEmReais / COTACAO_DOLAR;
        super.depositar(valorEmDolares);
    }

    // Método para ver o saldo convertido de volta para reais
    public double getSaldoEmReais() {
        return getSaldo() * COTACAO_DOLAR;
    }
}