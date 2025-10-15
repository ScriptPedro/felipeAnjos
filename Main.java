import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Clean Code", "Robert C. Martin", 99.90, 10);
        Livro livro2 = new Livro("DDD", "Eric Evans", 120.00, 5);

        Cliente cliente = new Cliente("João", "joao@email.com");

        Pedido pedido = new Pedido(cliente, Arrays.asList(livro1, livro2));

        GerenciadorDeEstoque estoque = new GerenciadorDeEstoque();
        Notificador notificador = new EmailNotificador();
        ProcessadorDePedidos processador = new ProcessadorDePedidos(estoque, notificador);

        processador.processar(pedido);
    }
}


