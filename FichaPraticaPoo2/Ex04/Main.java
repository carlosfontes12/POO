package FichaPraticaPoo2.Ex04;

public class Main {

    public static void main(String[] args) {

        Imovel imovel = new Imovel("Rua A", 123, "Lisboa", Tipo.CASA, 200.0, Acabamento.USADA, 3, 2, 50.0);

        Imovel imovel2 = new Imovel("Rua B", 456, "Porto", Tipo.APARTAMENTO, 150.0, Acabamento.NOVA, 2, 1, 0.0);

        System.out.println("=========================== Detalhes do Imóvel ===========================");
        imovel.imprimirDetalhes();
        System.out.println("=========================== ===========================");
        System.out.println("Valor do Imóvel: " + imovel.calcularValor());
        System.out.println("=========================== ===========================");
        imovel.setAcabamento(Acabamento.NOVA_COM_ALTO_ACABAMENTO);
        System.out.println("Trocado o acabamento");
        imovel.imprimirDetalhes();
        System.out.println("Valor do Imóvel: " + imovel.calcularValor());
        System.out.println("=========================== ===========================");
        System.out.println("Comparar valores de imóveis:");
        Imovel imovelMaisCaro = imovel.compararImoveis(imovel2);
        if (imovelMaisCaro != null) {
            System.out.println("O imóvel mais caro é:");
            imovelMaisCaro.imprimirDetalhes();
        }
    }

}
