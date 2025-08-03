package gof.Strategy;

public class ComportamentoFaminto implements Comportamento{
    @Override
    public void mover() {
        System.out.println("Se movendo em busca de alimento");
    }
}
