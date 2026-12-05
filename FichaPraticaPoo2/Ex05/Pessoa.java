package FichaPraticaPoo2.Ex05;

public class Pessoa {

  
    private String nome;
    private int idade;
    private String cidade;
    private String email;
    private String telemovel;



    public Pessoa(String nome, int idade, String cidade, String email, String telemovel) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telemovel = telemovel;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelemovel(String telemovel) {
        this.telemovel = telemovel;
    }

    

    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Cidade: " + cidade);
        System.out.println("Email: " + email);
        System.out.println("Telemovel: " + telemovel);
    }

}
