package memento;

public class ProdutoEstadoPromocional implements ProdutoEstado {
    private static ProdutoEstadoPromocional instance;

    private ProdutoEstadoPromocional() {}

    public static ProdutoEstadoPromocional getInstance() {
        if (instance == null) {
            instance = new ProdutoEstadoPromocional();
        }
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Promocional";
    }
}
