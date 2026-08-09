package exercicio1;

public class Pessoa {
    private String nome;
    private String email;

    public Pessoa(String nome, String email){
        this.nome = nome;
        this.email = email;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        if(nome.length() < 3){
            System.out.println("Nome inválido");
            return;
        }
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void apresentar(){
        System.out.println("Olá, meu nome é " + this.nome);
    }

    public void apresentar(String apelido){
        System.out.println("Olá, meu nome é " + this.nome
                + " mas pode me chamar de " + apelido);
    }

    public void logar() {
        System.out.println("Usuário logado");
    }
}
