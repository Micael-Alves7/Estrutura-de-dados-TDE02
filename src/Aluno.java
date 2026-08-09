public class Aluno extends Pessoa {

    private int matricula;

    public Aluno(String nome, int matricula) {
        super(nome);
        this.matricula = matricula;
    }

    @Override
    public  void apresentar() {
        super.apresentar();
        System.out.println("Matrícula: " + this.matricula);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
