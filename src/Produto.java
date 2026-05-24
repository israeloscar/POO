// Classe que representa um produto de uma loja
public class Produto {

    // Atributos do produto
    String nome;
    double preco;
    int quantidade;

    // Construtor — inicializa o produto com nome, preço e quantidade
    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Método que calcula o valor total do produto (preço × quantidade)
    double calcularTotal() {
        return preco * quantidade;
    }

    // Define como o produto é exibido como texto
    @Override
    public String toString() {
        return "Produto: " + nome + " - Preço: " + preco + " - Quantidade: " + quantidade;
    }
}