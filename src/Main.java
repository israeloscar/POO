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

        //----------------------------------------------------------------------------------------------------------------------------------

        // Cria três produtos com nome, preço e quantidade
        Produto arroz = new Produto("Arroz", 4.99, 15);
        Produto feijao = new Produto("Feijao", 9.99, 13);
        Produto galinha = new Produto("Galinha", 14.99, 18);

        // Encontra o produto mais caro comparando os preços
        Produto maisCaro = arroz;
        if (feijao.preco > maisCaro.preco) maisCaro = feijao;
        if (galinha.preco > maisCaro.preco) maisCaro = galinha;

        // Encontra o produto mais barato comparando os preços
        Produto maisBarato = arroz;
        if (feijao.preco < maisBarato.preco) maisBarato = feijao;
        if (galinha.preco < maisBarato.preco) maisBarato = galinha;

        // Exibe os dados e o total de cada produto
        System.out.printf(arroz + " | Total: R$ %.2f%n", arroz.calcularTotal());
        System.out.printf(feijao + " | Total: R$ %.2f%n", feijao.calcularTotal());
        System.out.printf(galinha + " | Total: R$ %.2f%n", galinha.calcularTotal());

        // Exibe o produto mais caro e o mais barato
        System.out.println("Produto mais caro: " + maisCaro.nome + " - R$ " + maisCaro.preco);
        System.out.println("Produto mais barato: " + maisBarato.nome + " - R$ " + maisBarato.preco);
    }
}