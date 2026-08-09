package exercicio1;

public class Turma {
    private int id;
    private String nome;
    private Professor professor;
    private Aluno[] alunos;
    private int numeroAlunos;

    public Turma(int id, String nome, Professor professor, int capacidade){
        this.id = id;
        this.nome = nome;
        this.professor = professor;
        this.numeroAlunos = 0;
        alunos = new Aluno[capacidade];
    }
    public void inserir(Aluno aluno){
        if (numeroAlunos == alunos.length) {
            System.out.println("Turma cheia. Fale com o orientador nacional.");
            return;
        }
        this.alunos[numeroAlunos] = aluno;
        numeroAlunos++;
    }

    public void listar(){
        for(int i = 0; i < numeroAlunos; i++){
            System.out.println((i + 1) + " - " +  alunos[i].getNome());
        }
    }
    }

