package universidade.prova;

public abstract class ProvaUniversidade {

    protected double av1;
    protected double av2;
    protected double av3;

    protected double pesoAV1;
    protected double pesoAV2;
    protected double pesoAV3;

    protected double mediaMinima;

    public ProvaUniversidade(double av1, double av2, double av3) {
        this.av1 = av1;
        this.av2 = av2;
        this.av3 = av3;
    }

    public abstract double calcularMedia();

    public abstract ProvaFinalUniversidade getProvaFinalUniversidade();

    public boolean aprovado() {
        return calcularMedia() >= mediaMinima;
    }

    public String getSituacao() {
        return aprovado() ? "APROVADO" : "REPROVADO";
    }

    public double getAv1() {
        return av1;
    }

    public double getAv2() {
        return av2;
    }

    public double getAv3() {
        return av3;
    }
}