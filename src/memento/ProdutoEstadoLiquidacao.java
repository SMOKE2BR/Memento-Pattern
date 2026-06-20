package memento;

public class ProdutoEstadoLiquidacao implements ProdutoEstado {
    private static ProdutoEstadoLiquidacao instance;

    private ProdutoEstadoLiquidacao() {}

    public static ProdutoEstadoLiquidacao getInstance() {
        if (instance == null) {
            instance = new ProdutoEstadoLiquidacao();
        }
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Liquidação";
    }
}
