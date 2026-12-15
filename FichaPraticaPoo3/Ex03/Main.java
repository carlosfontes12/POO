package POO.FichaPraticaPoo3.Ex03;

public class Main {

    public static void main(String[] args) {
        BarcoPesca barco = new BarcoPesca("Marujo", "Azul", "2020", 5, 1000, Marca.Bentz);
        Peixe peixe = new Peixe("Sardinha", 2.5, 10);
        Marisco marisco = new Marisco("Camarao", 1.2, 15);

        barco.pescarPeixe(peixe);
        barco.pescarMarisco(marisco);
    }

}
