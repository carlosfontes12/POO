package POO.FichaPraticaPoo3.Ex01;

import java.util.ArrayList;

public class MusicPlayer {

    private String criador;
    private ArrayList<Musica> programacaoMusical;

    public MusicPlayer(String criador) {
        this.criador = criador;
        this.programacaoMusical = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        programacaoMusical.add(musica);
    }

    public void removerMusica(int indiceRemover) {
        programacaoMusical.remove(indiceRemover);
    }

    public void imprimirRelatorioComNumero() {
        System.out.println("Programação musical do criador: " + criador);
        for (int i = 0; i < programacaoMusical.size(); i++) {
            this.programacaoMusical.get(i).exibirDetalhes();
        }
    }

    public void imprimirRelatorio() {
        System.out.println("Programação musical do criador: " + criador);
        for (Musica musica : this.programacaoMusical) {
            musica.exibirDetalhes();
        }
    }

    public void limparProgramacaoMusical() {
        this.programacaoMusical.clear();
    }

    public void trocarMusica(int indiceAtual, int indiceNovo) {
        if (indiceAtual >= 0 && indiceAtual < programacaoMusical.size() &&
            indiceNovo >= 0 && indiceNovo < programacaoMusical.size()) {
            Musica temp = programacaoMusical.get(indiceAtual);
            programacaoMusical.set(indiceAtual, programacaoMusical.get(indiceNovo));
            programacaoMusical.set(indiceNovo, temp);
        }
    }

    public void duracaoTotal() {
        int duracao = 0;
        for (Musica musica : this.programacaoMusical) {
            duracao += musica.getDuracao();
        }

        int horas = duracao / 3600;
        int resto = duracao % 3600;
        int minutos = resto / 60;
        int segundos = resto % 60;

        System.out.printf("Duração total: %02d:%02d:%02d%n", horas, minutos, segundos);
    }

    
}
