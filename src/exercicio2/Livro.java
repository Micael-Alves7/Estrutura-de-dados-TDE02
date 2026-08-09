package exercicio2;

public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean disponilidades;

    public Livro(String titulo, String autor, int numeroPaginas, boolean disponilidades) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.disponilidades = disponilidades;
    }

    public void exibirDetalhes(){
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Dísponivel: " + disponilidades);
    }

    public void reservar(){
        if (disponilidades == true){
            disponilidades = false;
            System.out.println("Livro reservado");
        }else {
            System.out.println("Livro já está reservado");
        }
    }

    public void devolver(){
        disponilidades = true;
        System.out.println("Livro devolvido");
    }

    public boolean getDisponibilidades() {
        return disponilidades;
    }
}
