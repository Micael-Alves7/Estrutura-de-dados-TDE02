public class Pessoa {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;

    }

    public void setNome(String nome) {
        if (nome.length() <3){
            System.out.println("Nome inválido");
            return;
        }
        this.nome = nome;
    }

    public void apresentar() {
        System.out.println("Olá, meu nome é " + this.nome);
    }

    public void apresentar(String apelido) {
        System.out.println("Meu nome é " + this.nome +
                " mas pode me chamar de " + apelido);
    }



}
