import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Livro> livros;

    public Pedido(Cliente cliente, List<Livro> livros) {
        this.cliente = cliente;
        this.livros = livros;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }
}

