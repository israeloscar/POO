// Classe que representa uma conta bancária
public class ContaBancaria {

    // Atributos da conta
    String titular;
    double saldo;

    // Construtor — inicializa a conta com titular e saldo inicial
    ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // Método que adiciona um valor ao saldo
    void depositar(double valor) {
        this.saldo += valor;
    }

    // Método que subtrai um valor do saldo
    void sacar(double valor) {
        this.saldo -= valor;
    }

    // Método que exibe o saldo atual da conta
    void exibirSaldo() {
        System.out.println("Saldo da conta de " + this.titular + ": R$ " + this.saldo);
    }
}