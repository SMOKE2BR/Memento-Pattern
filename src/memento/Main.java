package memento;

public class Main {
    static void main(String[] args) {
        Produto produto = new Produto();

        produto.setEstado(ProdutoEstadoNormal.getInstance());
        System.out.println("Estado atual: " + produto.getEstado().getNomeEstado());

        produto.setEstado(ProdutoEstadoPromocional.getInstance());
        System.out.println("Estado atual: " + produto.getEstado().getNomeEstado());

        produto.setEstado(ProdutoEstadoAumentado.getInstance());
        System.out.println("Estado atual: " + produto.getEstado().getNomeEstado());

        produto.setEstado(ProdutoEstadoLiquidacao.getInstance());
        System.out.println("Estado atual: " + produto.getEstado().getNomeEstado());

        // Restaurando para o estado inicial
        produto.restauraEstado(0);
        System.out.println("Estado restaurado: " + produto.getEstado().getNomeEstado());
    }
}
