package ImprimindoResumoDoLivro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ObrasLiterarias l = new ObrasLiterarias();

    System.out.print("Titulo: ");
    l.setTitulo(sc.nextLine());
    System.out.print("Autor: ");
    l.setAutor(sc.nextLine());
    System.out.print("Páginas: ");
    l.setPaginas(sc.nextInt());

    l.exibirResumo();
    sc.close();
    }
}
