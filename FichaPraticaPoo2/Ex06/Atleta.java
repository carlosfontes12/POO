package FichaPraticaPoo2.Ex06;

public class Atleta {

    private String nome;
    private String modalidade;
    private double altura;
    private double peso;
    private String pais;
    private int ranking;

    public Atleta(String nome, String modalidade, double altura, double peso, String pais, int ranking) {
        this.nome = nome;
        this.modalidade = modalidade;
        this.altura = altura;
        this.peso = peso;
        this.pais = pais;
        this.ranking = ranking;
    }

    public String getNome() {
        return nome;
    }

    public String getModalidade() {
        return modalidade;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public String getPais() {
        return pais;
    }

    public int getRanking() {
        return ranking;
    }


    public void exibirDetalhes() {
        System.out.println("Nome: " + nome + " | Modalidade: " + modalidade + " | Altura: " + altura + " | Peso: " + peso + "| País: " + pais + " | Ranking: " + ranking);

    }


}
