package gof.Strategy;

public class Teste {
    public static void main(String[] args) {

        Comportamento normal = new ComportamentoNormal();
        Comportamento faminto = new ComportamentoFaminto();
        Comportamento silencioso = new ComportamentoSilencioso();

        Robo robo = new Robo();

        robo.setComportamento(normal);
        robo.mover();

        robo.setComportamento(faminto);
        robo.mover();

        robo.setComportamento(silencioso);
        robo.mover();
    }
}
