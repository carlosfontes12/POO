package FichaPraticaPoo2.Ex03;

public class Main {
    public static void main(String[] args) {

        Animal ze = new Animal("Zé", "Gorila", "Congo", 500, new String[]{"bife", "couve", "sushi"}, ReinoAnimal.MAMIFERO);
        ze.exibirDetalhes();

        ze.comer("couve",1500);

        ze.exibirDetalhes();

        ze.comer("palha",10000);

        ze.exibirDetalhes();
    }
}
