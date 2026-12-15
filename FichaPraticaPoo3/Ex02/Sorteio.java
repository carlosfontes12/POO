package POO.FichaPraticaPoo3.Ex02;

import java.util.ArrayList;
import java.util.Random;

public class Sorteio {

    private String nome;
    private String premio;
    private ArrayList<Pessoa> listaParticipantes;

    public Sorteio(String nome, String premio) {
        this.listaParticipantes = new ArrayList<>();
        this.nome = nome;
        this.premio = premio;
    }

    public void inscreverParticipante(Pessoa participante) {
        listaParticipantes.add(participante);
    }

    public Pessoa sortear() {
        if (listaParticipantes.isEmpty()) {
            System.out.println("Não há participantes inscritos no sorteio '" + nome + "'.");
            return null;
        }

        Random rd = new Random();
        int indiceSorteado = rd.nextInt(listaParticipantes.size());
        return listaParticipantes.get(indiceSorteado);
    }

    public void imprimirParticipantes() {
        System.out.println("Participantes do sorteio '" + nome + "':");
        for (Pessoa participante : listaParticipantes) {
            System.out.println("- " + participante.getNome());
        }
    }

}
