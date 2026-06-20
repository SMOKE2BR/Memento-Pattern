package memento;

import java.util.ArrayList;
import java.util.List;

public class Produto {
    private ProdutoEstado estado;
    private List<ProdutoEstado> memento = new ArrayList<>();

    public ProdutoEstado getEstado() {
        return estado;
    }

    public void setEstado(ProdutoEstado estado) {
        this.estado = estado;
        memento.add(estado);
    }

    public void restauraEstado(int indice) {
        if (indice >= 0 && indice < memento.size()) {
            this.estado = memento.get(indice);
        }
    }

    public List<ProdutoEstado> getEstados() {
        return memento;
    }
}
