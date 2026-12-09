package FichaPraticaPoo2.Ex06;

public class Main {

    public static void main(String[] args) {


        Atleta atleta1 = new Atleta("Carlos", "Futsal", 165, 70, "Portugal", 1);
        Atleta atleta2 = new Atleta("Duarte", "Natação", 115, 45, "Espanha", 2);
        Atleta atleta3 = new Atleta("Vasco", "Basket", 195, 85, "Brasil", 3);
        Atleta atleta4 = new Atleta("Paulo", "Ballet", 155, 70, "Portugal", 3);

        Competicao cortaMato = new Competicao("Corta Mato CESAE - 2026", "Portugal",8);

        cortaMato.inscreverAtleta(atleta1);
        cortaMato.inscreverAtleta(atleta2);
        cortaMato.inscreverAtleta(atleta3);
        cortaMato.inscreverAtleta(atleta4);

        cortaMato.imprimirListaParticipantes();

        System.out.println("====================== pesquisa ======================");
        cortaMato.atletasDaCasa("Portugal");
    }
}
