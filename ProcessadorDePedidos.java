public class ProcessadorDePedidos {
    private GerenciadorDeEstoque gerenciadorDeEstoque;
    private Notificador notificador;

    public ProcessadorDePedidos(GerenciadorDeEstoque gerenciadorDeEstoque, Notificador notificador) {
        this.gerenciadorDeEstoque = gerenciadorDeEstoque;
        this.notificador = notificador;
    }

    public void processar(Pedido pedido) {
        gerenciadorDeEstoque.removerLivrosDoEstoque(pedido.getLivros());
        notificador.notificar(pedido.getCliente(), "Seu pedido foi processado com sucesso!");
    }
}

