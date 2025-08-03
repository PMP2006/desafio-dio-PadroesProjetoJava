package gof.Strategy;

public class ComportamentoSilencioso  implements Comportamento{
    @Override
    public void mover() {
        System.out.println("Se movendo discretamente");
    }
}
