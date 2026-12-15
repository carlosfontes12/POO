package POO.FichaPraticaPoo3.Ex01;

public class Main {

    public static void main(String[] args) {

        Musica musica1 = new Musica("Shape of You", "Pop", "Ed Sheeran", 183);
        Musica musica2 = new Musica("Bohemian Rhapsody", "Rock", "Queen", 200);
        Musica musica3 = new Musica("Imagine", "Pop", "John Lennon", 152);
        Musica musica4 = new Musica("Hotel California", "Rock", "Eagles", 178);
        Musica musica5 = new Musica("Stairway to Heaven", "Rock", "Led Zeppelin", 482);
        Musica musica6 = new Musica("Smells Like Teen Spirit", "Rock", "Nirvana", 301);

        musica1.exibirDetalhes();
        musica2.exibirDetalhes();
        musica3.exibirDetalhes();
        musica4.exibirDetalhes();
        musica5.exibirDetalhes();
        musica6.exibirDetalhes();

        MusicPlayer playList = new MusicPlayer("Carlos Fontes");

        System.out.println("Adicionando músicas à playlist:");
        playList.adicionarMusica(musica1);
        playList.adicionarMusica(musica2);
        playList.adicionarMusica(musica3);
        playList.adicionarMusica(musica4);
        playList.adicionarMusica(musica5);
        playList.adicionarMusica(musica6);
        System.out.println("Imprimindo relatório da playlist:");
        playList.imprimirRelatorio();
        System.out.println("trocar o indice 0 com o indice 5");
        playList.trocarMusica(0, 5);
        System.out.println("Imprimindo relatório da playlist após trocar músicas:");
        playList.imprimirRelatorio();
        System.out.println("remover a musica do indice 3");
        playList.removerMusica(3);
        System.out.println("Imprimindo relatório da playlist após remover música:");
        playList.imprimirRelatorio();
        System.out.println("Duração total da playlist:");

        playList.duracaoTotal();
    }
}
