package FichaPraticaPoo2.Ex01;

public class Main {

    public static void main(String[] args) {

        Carro carro1 = new Carro("Fiat", "Stilo", "cinzento", 1850, 120, 1600, TipoCombustivel.DIESEL, 6.5);
        Carro carro2 = new Carro("Kia", "Ceed", "cinzento", 1850, 140, 1600, TipoCombustivel.DIESEL, 5.0);
        Carro carro3 = new Carro("BMW", "M3", "preto", 2020, 450, 3000, TipoCombustivel.GASOLINA, 10.0);
        Carro carro4 = new Carro("Audi", "A4", "branco", 2015, 200, 2000, TipoCombustivel.DIESEL, 6.0);
        Carro carro5 = new Carro("xpto", "A4", "branco", 2015, 200, 2500, TipoCombustivel.DIESEL, 6.0);

        // chamar o metodo ligar. colocasse a variavel e depois a funçao
        carro1.ligar();
        System.out.println("-----");
        carro2.ligar();
        System.out.println("-----");
        carro3.ligar();
        System.out.println("-----");
        carro4.ligar();

        System.out.println("-----");
        System.out.println("CORRIDA 1");
        Carro vencedor1 = carro1.corrida(carro2);
        vencedor1.exibirDetalhes();
        System.out.println("-----");
        System.out.println("CORRIDA 2");
        Carro vencedor2 = carro2.corrida(carro3);
        vencedor2.exibirDetalhes();
        System.out.println("-----");

        /*carro3.corrida(carro4);
        System.out.println("-----");
        carro4.corrida(carro5);*/

        System.out.println("CORRIDA FINAL");
        if (vencedor1 != null && vencedor2 != null) {
            Carro vencedorFinal = vencedor1.corrida(vencedor2);
            vencedorFinal.exibirDetalhes();
        }
        System.out.println("-----");
        System.out.println("CONSUMO");
        System.out.println("Carro: " + vencedor1.corrida(vencedor2).getMarca() + " consumo: " + vencedor1.corrida(vencedor2).calcularConsumo(65));
    }
}
