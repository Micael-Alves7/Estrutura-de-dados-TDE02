//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       // System.out.println("Bem vindos a POO!");

            Pessoa p1 = new Pessoa("Micael");
            //p1.setNome("Guanabara");

            p1.apresentar("alemao");

        //System.out.println(p1.getNome());

        Aluno a1 = new Aluno("Amuzu", 2025);
        a1.setMatricula(2023);
        a1.apresentar();

    }
}