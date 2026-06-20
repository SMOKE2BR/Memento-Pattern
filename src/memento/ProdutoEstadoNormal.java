package memento;

public class ProdutoEstadoNormal implements ProdutoEstado {
    private static ProdutoEstadoNormal instance;

    private ProdutoEstadoNormal() {}

    public static ProdutoEstadoNormal getInstance() {
        if (instance == null) {
            instance = new ProdutoEstadoNormal();
        }
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Normal";
    }
}
