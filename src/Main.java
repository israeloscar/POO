public class Main {
    public static void main(String[] args) {

        // Cria duas contas bancárias com titular e saldo inicial
        ContaBancaria contaIsrael = new ContaBancaria("Israel", 96.00);
        ContaBancaria contaEmilly = new ContaBancaria("Emily", 100.00);

        // Realiza operações nas contas
        contaIsrael.depositar(200.00); // deposita R$ 200 na conta do Israel
        contaEmilly.sacar(60.00);      // saca R$ 60 da conta da Emily

        // Exibe o saldo final das duas contas
        contaIsrael.exibirSaldo();
        contaEmilly.exibirSaldo();
    }
}