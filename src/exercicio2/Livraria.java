package exercicio2;

public class Livraria {
    private Livro[] livros;

    public Livraria(Livro[] livros) {
        this.livros = livros;
    }

    public void inserirLivros(Livro livro){
        for (int i = 0; i < livros.length; i++){
            if(livros [i] == null) {
                livros[i] = livro;
                return;
            }
        }
    }

    public void listarLivros(){
        for (int i = 0; i < livros.length; i++){
            if(livros[i] != null){
                livros[i].exibirDetalhes();
            }
        }
    }

    public void listarDisponiveis(){
        for (int i = 0; i < livros.length; i++) {
            if( livros[i] != null && livros[i].getDisponibilidades()) {
                livros[i].exibirDetalhes();
            }
        }

    }
}
