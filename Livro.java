public class Livro {
    private String nome;
    private String autor;
    private Double valor;
    private int estoque;

    // Construtor correto
    public Livro(String nome, String autor, Double valor, int estoque) {
        this.nome = nome;
        this.autor = autor;
        this.valor = valor;
        this.estoque = estoque;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getAutor() {
        return autor;
    }

    public Double getValor() {
        return valor;
    }

    public int getEstoque() {
        return estoque;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public void setEstoque(int estoque) {
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque não pode ser negativo");
        }
        this.estoque = estoque;
    }

    // Método para remover livros do estoque
    public void removerLivrosDoEstoque(int quantidade) {
        if (estoque < quantidade) {
            throw new IllegalArgumentException("Estoque insuficiente");
        }
        this.estoque -= quantidade;
    }
}

