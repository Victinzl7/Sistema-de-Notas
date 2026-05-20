package universidade.prova;

public abstract class ProvaFinalUniversidade {

    protected double notaProvaFinal;
    protected double pesoProvaFinal;

    protected ProvaUniversidade provaUniversidade;

    public ProvaFinalUniversidade(ProvaUniversidade provaUniversidade,
                                  double notaProvaFinal) {

        this.provaUniversidade = provaUniversidade;
        this.notaProvaFinal = notaProvaFinal;
    }

    public abstract boolean habilitadoRealizarProva();
}