package exercicio1;

public class Teste {
    public static void main(String[] args) {
        Professor p1 = new Professor("Juliano", "juliano@gmail");
        Turma t1 = new Turma(123, "Estruturas de dados",p1, 5);
        Aluno a1 = new Aluno("Felipe", "felipe@gmail", 123 );
        Aluno a2 = new Aluno("Carlos", "carlos@gmail", 234);

        Pessoa pessoa;

        pessoa = p1;
        pessoa.logar();

        pessoa = a1;
        pessoa.logar();

        pessoa = a2;
        pessoa.logar();
}
}
