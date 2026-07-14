import java.util.ArrayList;

public class Cadastro {

    ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos() {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        }

        for (Produto produto : produtos) {
            produto.mostrarProduto();
            System.out.println("----------------");
        }
    }
}