package RelatorioDoProduto;

public class Produto {

    private String nome;
    private int quantidade;
    private double preco;

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String ExibirEstoque(){
        return String.format(
                "Produto: %s \nPreço: R$ %.2f \nQuantidade em estoque: %d" ,
                nome, preco, quantidade
        );
    }
}