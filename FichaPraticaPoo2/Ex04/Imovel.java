package FichaPraticaPoo2.Ex04;

public class Imovel {

    private String rua;
    private int numeroPorta;
    private String cidade;
    private Tipo tipoImovel;
    private double areaTotal;
    private Acabamento acabamento;
    private int numeroQuartos;
    private int numeroCasasBanho;
    private double areaPiscina;

//construtor
    public Imovel(String rua, int numeroPorta, String cidade, Tipo tipoImovel, double areaTotal, Acabamento acabamento,
            int numeroQuartos, int numeroCasasBanho, double areaPiscina) {
        this.rua = rua;
        this.numeroPorta = numeroPorta;
        this.cidade = cidade;
        this.tipoImovel = tipoImovel;
        this.areaTotal = areaTotal;
        this.acabamento = acabamento;
        this.numeroQuartos = numeroQuartos;
        this.numeroCasasBanho = numeroCasasBanho;
        this.areaPiscina = areaPiscina;
    }

    //gets
    public String getRua() {
        return rua;
    }

    public int getNumeroPorta() {
        return numeroPorta;
    }

    public String getCidade() {
        return cidade;
    }

    public Tipo getTipoImovel() {
        return tipoImovel;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public Acabamento getAcabamento() {
        return acabamento;
    }

    public int getNumeroQuartos() {
        return numeroQuartos;
    }

    public int getNumeroCasasBanho() {
        return numeroCasasBanho;
    }

    public double getAreaPiscina() {
        return areaPiscina;
    }

    //sets
    public void setRua(String rua) {
        this.rua = rua;
    }

    public void setNumeroPorta(int numeroPorta) {
        this.numeroPorta = numeroPorta;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setTipoImovel(Tipo tipoImovel) {
        this.tipoImovel = tipoImovel;
    }

    public void setAreaTotal(double areaTotal) {
        this.areaTotal = areaTotal;
    }

    public void setAcabamento(Acabamento acabamento) {
        this.acabamento = acabamento;
    }

    public void setNumeroQuartos(int numeroQuartos) {
        this.numeroQuartos = numeroQuartos;
    }

    public void setNumeroCasasBanho(int numeroCasasBanho) {
        this.numeroCasasBanho = numeroCasasBanho;
    }

    public void setAreaPiscina(double areaPiscina) {
        this.areaPiscina = areaPiscina;
    }

    public void imprimirDetalhes() {
        System.out.println("Rua: " + rua + "| Número da Porta: " + numeroPorta + "| Cidade: " + cidade + "| Tipo de Imóvel: " + tipoImovel);
        System.out.println("Área Total: " + areaTotal + "| Acabamento: " + acabamento + "| Número de Quartos: " + numeroQuartos + "| Número de Casas de Banho: " + numeroCasasBanho + "| Área da Piscina: " + areaPiscina);
    }

    public double calcularValor() {

        double valorBase = areaTotal * 1000; // Exemplo de cálculo base
        switch (tipoImovel) {
            case CASA:
                valorBase *= 3;
                break;
            case APARTAMENTO:
                valorBase *= 1;
                break;
            case MANSAO:
                valorBase *= 5;
                break;
        }
        switch (acabamento) {
            case USADA:
                valorBase *= 0.9;
                break;
            case NOVA:
                valorBase *= 1;
                break;
            case NOVA_COM_ALTO_ACABAMENTO:
                valorBase *= 1.25;
                break;
            case PARA_RESTAURO:
                valorBase *= 0.5;
                break;

        }
        valorBase = valorBase + (7500 * numeroQuartos);
        valorBase = valorBase + (10500 * numeroCasasBanho);
        valorBase = valorBase + (1000 * areaPiscina);

        return valorBase;
    }

    public Imovel compararImoveis (Imovel outroImovel) {
        double valorAtual = this.calcularValor();
        double valorOutro = outroImovel.calcularValor();

        if (valorAtual > valorOutro) {
            return this;
        } else if (valorAtual < valorOutro) {
            return outroImovel;
        } else {
            System.out.println("Os imóveis têm o mesmo valor.");
            return null;
        }

    }

}
