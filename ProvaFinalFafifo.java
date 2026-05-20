package universidade.prova;

public class ProvaFinalFafifo extends ProvaFinalUniversidade {

    public ProvaFinalFafifo(ProvaUniversidade provaUniversidade,
                            double notaProvaFinal) {

        super(provaUniversidade, notaProvaFinal);

        pesoProvaFinal = 3;
    }

    @Override
    public boolean habilitadoRealizarProva() {
        return !provaUniversidade.aprovado();
    }

    public double calcularNovaMedia() {

        return ((provaUniversidade.getAv1() * 1) +
                (provaUniversidade.getAv2() * 1) +
                (notaProvaFinal * 3)) / 5;
    }
}
