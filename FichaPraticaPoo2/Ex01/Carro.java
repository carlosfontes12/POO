package FichaPraticaPoo2.Ex01;

public class Carro {

    private String marca;
    private String modelo;
    private String cor;
    private int anoFabrico;
    private int potencia;
    private int cilindrada;
    private TipoCombustivel tipoCombustivel;
    private double consumoLitros100Km;

    //constructor


    public Carro(String marca, String modelo, String cor, int anoFabrico, int potencia, int cilindrada, TipoCombustivel tipoCombustivel, double consumoLitros100Km) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.tipoCombustivel = tipoCombustivel;
        this.consumoLitros100Km = consumoLitros100Km;
    }

    //gets
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public int getAnoFabrico() {
        return anoFabrico;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public double getConsumoLitros100Km() {
        return consumoLitros100Km;
    }

    //sets
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setAnoFabrico(int anoFabrico) {
        this.anoFabrico = anoFabrico;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public void setTipoCombustivel(TipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public void setConsumoLitros100Km(double consumoLitros100Km) {
        this.consumoLitros100Km = consumoLitros100Km;
    }


    //método para ligar o carro
    public void ligar() {
        int idade = 2026 - anoFabrico;

        if (idade > 30 && tipoCombustivel.equals(TipoCombustivel.DIESEL)) {
            System.out.println("Deita um pouco de fumo... Custa a pegar... O carro está ligado! Vrum-vrum-vrum");
        } else if (idade > 30 && !tipoCombustivel.equals(TipoCombustivel.DIESEL)) {
            System.out.println("Custa a pegar... O carro está ligado! Vrum-vrum-vrum");
        } else if (idade <= 30 && potencia >= 250) {
            System.out.println("O carro está ligado! VRUUMMMMMMMMMM");
        } else {
            System.out.println("O carro está ligado! Vruuummmm");
        }
    }


    public int idade() {

        return 2026 - this.anoFabrico;
    }

    public Carro corrida(Carro adversario) {
        // 1. Critério: Potência (ganha o maior)
        if (this.potencia > adversario.potencia) {
            return this;
        } else if (this.potencia < adversario.potencia) {
            return adversario;
        }

        // 2. Desempate: Cilindrada (ganha o maior)
        if (this.cilindrada > adversario.cilindrada) {
            return this;
        } else if (this.cilindrada < adversario.cilindrada) {
            return adversario;
        }

        // 3. Desempate: Idade (nota: verifica se ganha o mais novo ou o mais velho)
        if (this.idade() > adversario.idade()) {
            return this;
        } else if (this.idade() < adversario.idade()) {
            return adversario;
        }

        // Se empatar em todos os critérios
        System.out.println("Empate");
        return null;
    }

    public void exibirDetalhes(){
        System.out.println(this.marca + " |" + this.modelo + "| " + this.cor);
    }

    public double calcularConsumo(double distancia) {

        double consumo = (this.consumoLitros100Km / distancia) * 100;

        return consumo;
    }


}

