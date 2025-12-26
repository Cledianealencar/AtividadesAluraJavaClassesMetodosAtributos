package RelatorioDoProduto;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto produto = new Produto();

        System.out.println("Adicionar produto");
        System.out.print("Nome: ");
        produto.setNome(scanner.nextLine());
        System.out.print("Preço: ");
        produto.setPreco(scanner.nextDouble());
        System.out.print("Quantidade: ");
        produto.setQuantidade(scanner.nextInt());

        System.out.println("=============================================");

        System.out.println(produto.ExibirEstoque());
        scanner.close();
    }
}
