package ImprimindoResumoDoLivro;

public class ObrasLiterarias {
    private String titulo;
    private String autor;
    private int paginas;

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    void exibirResumo() {
        System.out.printf(
                "\"%s\" de %s com %d páginas%n",
                titulo, autor, paginas
        );
    }
}