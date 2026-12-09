package FichaPraticaPoo2.Ex05;

public class Main {

    public static void main(String[] args) {

      Pessoa pessoa1= new Pessoa("Carlos Fontes", 39, "Maia", "carlos@gmail.com", "911111111");
      Pessoa pessoa2= new Pessoa("Robson Carlos", 30, "Maia", "robson@gmail.com", "922222222");
      Pessoa pessoa3= new Pessoa("Ana Silva", 23, "Lisboa", "ana@gmail.com", "933333333");
      Pessoa pessoa4= new Pessoa("Rita Silva", 19, "Algarve", "rita@gmail.com", "944444444");

      Agenda agenda1 = new Agenda(25);
      Agenda agenda2 = new Agenda(15);

      System.out.println("==================================DETALHES=================================================");
      pessoa1.exibirDetalhes();
      pessoa2.exibirDetalhes();
      pessoa3.exibirDetalhes();
      pessoa4.exibirDetalhes();
      System.out.println("===========================================================================================");
      System.out.println("====================================ADICIONAR PESSOA A AGENDA==============================");
      agenda1.adicionarPessoa(pessoa1);
      agenda1.adicionarPessoa(pessoa2);
      System.out.println("==========================================LISTAR PESSOA====================================");
      agenda1.listarContactos();
      System.out.println("==============================ADICIONAR PESSOA A AGENDA====================================");
      agenda1.adicionarPessoa(pessoa3);
      agenda1.adicionarPessoa(pessoa4);
      System.out.println("==========================================LISTAR PESSOA====================================");
      agenda1.listarContactos();
      System.out.println("====================================PESQUISA POR CIDADE====================================");
      agenda1.pesquisarContactos("Maia");








    }

}