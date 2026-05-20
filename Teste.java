package universidade.prova;
import universidade.prova.ProvaAV3UCB;
import universidade.prova.ProvaFafifo;
import universidade.prova.ProvaFinalFafifo;
import universidade.prova.ProvaUCB;

public class Teste {

    public static void main(String[] args) {

        ProvaUCB ucb = new ProvaUCB(5, 8, 9);

        System.out.println("===== UCB =====");

        System.out.println("Media: " + ucb.calcularMedia());

        System.out.println("Situacao: " + ucb.getSituacao());

        ProvaAV3UCB av3 =
                (ProvaAV3UCB) ucb.getProvaFinalUniversidade();

        System.out.println("Nova Media AV3: "
                + av3.calcularNovaMedia());

      

        ProvaFafifo fafifo = new ProvaFafifo(5, 4, 7);

        System.out.println("\n===== FAFIFO =====");

        System.out.println("Media: "
                + fafifo.calcularMedia());

        System.out.println("Situacao: "
                + fafifo.getSituacao());

        ProvaFinalFafifo finalFafifo =
                (ProvaFinalFafifo)
                fafifo.getProvaFinalUniversidade();

        System.out.println("Habilitado Final: "
                + finalFafifo.habilitadoRealizarProva());

        System.out.println("Nova Media Final: "
                + finalFafifo.calcularNovaMedia());
    }
}