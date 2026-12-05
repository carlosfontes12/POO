package FichaPraticaPoo2.Ex05;

public class Agenda {

    private int ano_criacao=2025;
    private Pessoa[] listaContatos;
    
    



    public Agenda(int listaContatos) {
        this.listaContatos = new Pessoa[listaContatos];
    }

    public Pessoa[] getListaContatos() {
        return listaContatos;
    }

    public void adicionarPessoa(Pessoa pessoa) {

        Pessoa [] contatos = this.getListaContatos();
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i] == null) {
                contatos[i] = pessoa;
                break;
            }
        }
    }
    



}

