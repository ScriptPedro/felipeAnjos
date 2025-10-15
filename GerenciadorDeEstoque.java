

import java.util.List;




public class GerenciadorDeEstoque {
    public void removerLivrosDoEstoque(List<Livro> livros) {
        for (Livro livro : livros) {
            livro.removerLivrosDoEstoque(1);
        }
    }
}