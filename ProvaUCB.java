package universidade.prova;

public class ProvaUCB extends ProvaUniversidade {

    public ProvaUCB(double av1, double av2, double av3) {

        super(av1, av2, av3);

        pesoAV1 = 1;
        pesoAV2 = 1;
        pesoAV3 = 1;

        mediaMinima = 7;
    }

    @Override
    public double calcularMedia() {
        return (av1 + av2) / 2;
    }

    @Override
    public ProvaFinalUniversidade getProvaFinalUniversidade() {
        return new ProvaAV3UCB(this, av3);
    }
}