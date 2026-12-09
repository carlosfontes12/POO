package FichaPraticaPoo2.Ex05;

public class Agenda {

    private int ano_criacao = 2025;
    private Pessoa[] listaContatos;


    /**
     * Método construtor para <b>Agenda</b>
     *
     * @param maxContactos - Número máximo de <b>Pessoas</b> na <b>Agenda</b>
     */
    public Agenda(int maxContactos) {
        this.listaContatos = new Pessoa[maxContactos];
    }

    public Pessoa[] getListaContatos() {
        return listaContatos;
    }



    public void adicionarPessoa(Pessoa pessoa) {


        for (int i = 0; i < this.listaContatos.length; i++) {
            if (this.listaContatos[i] == null) {
                this.listaContatos[i] = pessoa;
                break;
            }
        }
    }


    public void listarContactos() {


        for (int i = 0; i < this.listaContatos.length; i++) {
            if (this.listaContatos[i] != null) {
                this.listaContatos[i].exibirDetalhes();

            }
        }
    }

    public void pesquisarContactos( String cidadePesquisa){
        for (int i = 0; i < this.listaContatos.length; i++){

            if (listaContatos[i]!=null){
                if (cidadePesquisa.equalsIgnoreCase(listaContatos[i].getCidade())){
                listaContatos[i].exibirDetalhes();

        }
            }
        }
    }





}

