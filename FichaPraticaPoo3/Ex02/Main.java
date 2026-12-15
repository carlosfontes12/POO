package POO.FichaPraticaPoo3.Ex02;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Carlos", 25, "123456789", "carlos@example.com");
        Pessoa p2 = new Pessoa("Ana", 30, "987654321", "ana@example.com");
        Pessoa p3 = new Pessoa("João", 28, "456789123", "joao@example.com");
        Pessoa p4 = new Pessoa("Maria", 22, "321654987", "maria@example.com");
        Pessoa p5 = new Pessoa("Pedro", 35, "654987321", "pedro@example.com");
        Pessoa p6 = new Pessoa("Luisa", 27, "789123456", "luisa@example.com");
        Pessoa p7 = new Pessoa("Rafael", 29, "321987654", "rafael@example.com");

        ArrayList<Pessoa> participantes = new ArrayList<>();

        System.out.println("Inscrevendo participantes no sorteio...");
        Sorteio sorteio = new Sorteio("Sorteio de Verão", "Viagem");
        sorteio.inscreverParticipante(p1);
        sorteio.inscreverParticipante(p2);
        sorteio.inscreverParticipante(p3);
        sorteio.inscreverParticipante(p4);
        sorteio.inscreverParticipante(p5);
        sorteio.inscreverParticipante(p6);
        sorteio.inscreverParticipante(p7);

        System.out.println("Lista de participantes inscritos:");
        sorteio.imprimirParticipantes();
        Pessoa vencedor = sorteio.sortear();
        System.out.println("\nO vencedor é:");
        vencedor.imprimirDetalhes();
    }

}
