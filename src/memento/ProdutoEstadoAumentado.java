package memento;

public class ProdutoEstadoAumentado implements ProdutoEstado {
    private static ProdutoEstadoAumentado instance;

    private ProdutoEstadoAumentado() {}

    public static ProdutoEstadoAumentado getInstance() {
        if (instance == null) {
            instance = new ProdutoEstadoAumentado();
        }
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Preço Aumentado";
    }
}
