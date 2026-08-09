package exercicio1;

public class Aluno extends Pessoa{

    private int matricula;

    public Aluno(String nome, String email, int matricula) {
        super(nome,email);
        this.matricula = matricula;
    }
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Matrícula: " + this.matricula);
    }

    @Override
    public void logar() {
        System.out.println("Aluno logado");
    }


}


