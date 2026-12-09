package FichaPraticaPoo2.Ex06;

public class Competicao {

    private String nomeCompeticao;
    private String pais;
    private Atleta[] listaParticipantes;


    public Competicao(String nomeCompeticao, String pais, int maxInscritos) {
        this.nomeCompeticao = nomeCompeticao;
        this.pais = pais;
        this.listaParticipantes = new Atleta[maxInscritos];
    }



    public void inscreverAtleta(Atleta novoInscrito) {

        for (int i = 0; i < this.listaParticipantes.length; i++) {

            if (this.listaParticipantes[i] == null) {
                this.listaParticipantes[i] = novoInscrito;
                System.out.println("Atleta inscrito (" + this.nomeCompeticao + "): " + novoInscrito.getNome());
                return;
            }
}
        System.out.println("Inscrições completas para " + this.nomeCompeticao);
    }

    public void imprimirListaParticipantes() {
        System.out.println("============================ " + this.nomeCompeticao + " ============================ ");
        for (int i = 0; i < this.listaParticipantes.length; i++) {
            if (this.listaParticipantes[i] != null) {
                this.listaParticipantes[i].exibirDetalhes();
            }

        }
}

public void atletasDaCasa( String paisCompeticao){
    for (int i = 0; i < this.listaParticipantes.length; i++) {
        if (this.listaParticipantes[i] != null) {
            if(paisCompeticao.equalsIgnoreCase(listaParticipantes[i].getPais())){
                listaParticipantes[i].exibirDetalhes();
            }
        }

}
}

    public String getNomeCompeticao() {
        return nomeCompeticao;
    }

    public String getPais() {
        return pais;
    }

    public Atleta[] getListaParticipantes() {
        return listaParticipantes;
    }
}