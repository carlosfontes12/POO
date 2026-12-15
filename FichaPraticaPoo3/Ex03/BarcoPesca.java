package POO.FichaPraticaPoo3.Ex03;

import java.util.ArrayList;

public class BarcoPesca {

    private String nome;
    private String cor;
    private String anoFabrico;
    private int tripulacao;
    private double capacidadeCarga;
    private Marca marca;
    private ArrayList<Peixe> peixesPescados;
    private ArrayList<Marisco> mariscoPescado;

    public BarcoPesca(String nome, String cor, String anoFabrico, int tripulacao, double capacidadeCarga, Marca marca) {
        this.nome = nome;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
        this.tripulacao = tripulacao;
        this.capacidadeCarga = capacidadeCarga;
        this.marca = marca;
        this.peixesPescados = new ArrayList<>();
        this.mariscoPescado = new ArrayList<>();
    }

    public double pesoAtual() {
        double peso = 0;
        for (Peixe peixe : this.peixesPescados) {
            peso += peixe.getPeso();
        }
        for (Marisco marisco : this.mariscoPescado) {
            peso += marisco.getPeso();
        }
        return peso;
    }

    public void pescarPeixe(Peixe peixe) {
        if (pesoAtual() + peixe.getPeso() <= capacidadeCarga) {
            peixesPescados.add(peixe);
            System.out.println(peixe.getEspecie() + " pescado(a) com sucesso!");
        } else {
            System.out.println("Erro: o barco não aguenta com " + peixe.getEspecie() + " (" + peixe.getPeso() + " kg).");
        }
    }

    public void pescarMarisco(Marisco marisco) {
        if (pesoAtual() + marisco.getPeso() <= capacidadeCarga) {
            mariscoPescado.add(marisco);
            System.out.println(marisco.getEspecie() + " pescado(a) com sucesso!");
        } else {
            System.out.println("Erro: o barco não aguenta com " + marisco.getEspecie() + " (" + marisco.getPeso() + " kg).");
        }
    }

    public void largarPeixe(int posicao) {
        if (posicao >= 0 && posicao < peixesPescados.size()) {
            Peixe removido = peixesPescados.remove(posicao);
            System.out.println(removido.getEspecie() + " largado(a) com sucesso!");
        } else {
            System.out.println("Erro: não existe nenhum peixe na posição " + posicao + ".");
        }
    }

    public void largarMarisco(int posicao) {
        if (posicao >= 0 && posicao < mariscoPescado.size()) {
            Marisco removido = mariscoPescado.remove(posicao);
            System.out.println(removido.getEspecie() + " largado(a) com sucesso!");
        } else {
            System.out.println("Erro: não existe nenhum marisco na posição " + posicao + ".");
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Peixe peixe : this.peixesPescados) {
            total += peixe.getPeso() * peixe.getPrecoKg();
        }
        for (Marisco marisco : this.mariscoPescado) {
            total += marisco.getPeso() * marisco.getPrecoKg();
        }
        return total;
    }

    public double salarioTripulacao() {
        double paraTripulacao = calcularTotal() * 0.6; // o capitão fica com 40%
        return paraTripulacao / this.tripulacao;
    }
}
