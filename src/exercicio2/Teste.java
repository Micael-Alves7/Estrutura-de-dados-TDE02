package exercicio2;

public class Teste {
    public static void main(String[] args) {
        Livro[] livro = new Livro[3];
        Livraria livraria = new Livraria(livro);

        Livro livro1 = new Livro("Menino maluquinho","Fernando",300, true);
        Livro livro2 = new Livro("Banana de pijama","Paulo",400, true);
        Livro livro3 = new Livro("Os tres porquinhos","José", 500,true );

        livraria.inserirLivros(livro1);
        livraria.inserirLivros(livro2);
        livraria.inserirLivros(livro3);

        System.out.println();

        System.out.println("--Listando todos os livros--");
        livraria.listarLivros();

        System.out.println();

        System.out.println("--Resenvando livros--");
        livro1.reservar();

        System.out.println();

        System.out.println("--Livros disponíveis--");
        livraria.listarDisponiveis();

        System.out.println();

        System.out.println("--Devolvendo livros--");
        livro1.devolver();

        System.out.println();

        System.out.println("Livros disponíveis depois de devolver");
        livraria.listarDisponiveis();





    }


}
