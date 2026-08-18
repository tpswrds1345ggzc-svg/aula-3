// Mesmo pacote de Conta (contas), por isso NÃO precisa de "import contas.Conta;".
//
// Declara o pacote; a pasta contas/ precisa existir e ter exatamente este nome.
package contas;

// ============================================================================
//  TODO -- EXERCÍCIO 4 (enunciado completo em EXERCICIOS.md)
// ============================================================================
//
//  Esta classe está VAZIA de propósito: hoje ela só herda de Conta e não
//  acrescenta nada. Uma subclasse assim não justifica existir -- é o mesmo
//  problema que ContaCorrente e ContaPoupanca tinham antes de ganharem
//  regra própria. Seu trabalho é dar uma razão para ela.
//
//  A regra do investimento: o imposto NÃO incide sobre o saldo, e sim sobre o
//  LUCRO. Aplicou R$ 1.000 e o saldo está R$ 1.100? O IR de 22,5% incide sobre
//  os R$ 100 de rendimento. Sem lucro, imposto zero.
//
//  1. TODO: constante  private static final double ALIQUOTA_IR = 0.225;
//  2. TODO: atributo   private double totalAplicado;   (soma do que o cliente depositou)
//  3. TODO: sobrescrever depositar(double, String) para somar em totalAplicado
//  4. TODO: criar aplicarRendimento(double percentual)
//  5. TODO: sobrescrever calcularImposto() -> (saldo - totalAplicado) * ALIQUOTA_IR,
//           nunca negativo
//
//  CUIDADO: o rendimento não é dinheiro aplicado pelo cliente, é lucro. Se o
//  aplicarRendimento() somar em totalAplicado, o lucro fica sempre zero e o
//  imposto some. Dica: depositar(...) e super.depositar(...) não são a mesma
//  chamada quando existe sobrescrita.
//
//  Confira com estes números:
//      depositar(1000)          -> saldo 1000.00 | imposto  0.00
//      aplicarRendimento(0.10)  -> saldo 1100.00 | imposto 22.50
//
//  TODO do EXERCÍCIO 3: quando Conta ganhar o método abstrato tipoDeConta(),
//  esta classe para de compilar até implementá-lo. Devolva "Investimento".
//
// ============================================================================

// >>> HERANÇA: ContaInvestimento É uma Conta -- por enquanto, só isso.


public class ContaInvestimento extends Conta {

    // Constante do IR (Exercício 4)
    private static final double ALIQUOTA_IR = 0.225;

    // Atributo para somar tudo o que o cliente depositou (Exercício 4)
    private double totalAplicado;

    public ContaInvestimento(String titular, String numero) {
        super(titular, numero);
        this.totalAplicado = 0.0;
    }

    // Sobrescreve depositar para somar no totalAplicado além do saldo
    @Override
    public void depositar(double valor) {
        super.depositar(valor);
        this.totalAplicado += valor;
    }

    // Método para aplicar rendimento percentual
    public void aplicarRendimento(double percentual) {
        double rendimento = getSaldo() * (percentual / 100.0);
        super.depositar(rendimento); // o rendimento entra como depósito/ganho
    }

    // Método de cálculo de imposto obrigatório da classe mãe (Exercício 4)
    @Override
    public double calcularImposto() {
        // O imposto incide sobre o lucro (Saldo atual - Total Aplicado)
        double lucro = getSaldo() - totalAplicado;
        if (lucro > 0) {
            return lucro * ALIQUOTA_IR;
        }
        return 0.0;
    }

    @Override
    public String tipoDeConta() {
        return "Conta Investimento";
    }
}
