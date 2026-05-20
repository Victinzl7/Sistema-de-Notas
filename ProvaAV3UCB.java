package universidade.prova;

public class ProvaAV3UCB extends ProvaFinalUniversidade {

    public ProvaAV3UCB(ProvaUniversidade provaUniversidade,
                       double notaProvaFinal) {

        super(provaUniversidade, notaProvaFinal);

        pesoProvaFinal = 1;
    }

    @Override
    public boolean habilitadoRealizarProva() {
        return true;
    }

    public double calcularNovaMedia() {

        double menorNota = Math.min(
                provaUniversidade.getAv1(),
                provaUniversidade.getAv2()
        );

        double maiorNota = Math.max(
                provaUniversidade.getAv1(),
                provaUniversidade.getAv2()
        );

        return (maiorNota + notaProvaFinal) / 2;
    }
}