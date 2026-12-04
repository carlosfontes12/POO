package FichaPraticaPoo2.Ex03;

import static FichaPraticaPoo2.Ex03.ReinoAnimal.*;

public class Animal {

    private String nome;
    private String especie;
    private String paisOrigem;
    private double pesoKg;
    private String[] alimentacao;
    private ReinoAnimal reino;

    public Animal(String nome, String especie, String paisOrigem, double pesoKg, String[] alimentacao, ReinoAnimal reino) {
        this.nome = nome;
        this.especie = especie;
        this.paisOrigem = paisOrigem;
        this.pesoKg = pesoKg;
        this.alimentacao = alimentacao;
        this.reino = reino;
    }

    public void exibirDetalhes() {
        System.out.println("\n==========================================");
        System.out.println(this.especie + " | " + this.nome + " | " + this.paisOrigem + " | " + this.pesoKg + " Kg. | " + this.reino);
        System.out.print("Come: ");
        for (int i = 0; i < this.alimentacao.length; i++) {
            System.out.print(this.alimentacao[i] + " , ");
        }
        System.out.println("\n");
    }

    public void fazerBarulho() {
        if (this.reino.equals(MAMIFERO)) {
            System.out.println("Tinoninoni");
        }else if (ANFIBIO.equals(this.reino)) {
            System.out.println("Brrrrrr");
        } else if (AVE.equals(this.reino)) {
            System.out.println("Kwak Kwak");
        }else if (PEIXE.equals(this.reino)) {
            System.out.println("Blub Blub Splash");
        }else if (REPTIL.equals(this.reino)) {
            System.out.println("Psssssss");
        }
    }


    public void comer(String alimento, double pesoGr) {

        boolean gostaComida = false;

        for (int i = 0; i < this.alimentacao.length; i++) {

            if (this.alimentacao[i].equalsIgnoreCase(alimento)) {
                gostaComida = true;

            }
        }

        if (gostaComida) {
            System.out.println("Comeu e gostou de " + alimento);
            this.pesoKg += pesoGr / 1000;
            System.out.println(this.nome + " está contente");
            fazerBarulho();
        } else {
            System.out.println(this.nome + " não gosta de " + alimento);
        }


    }
}
