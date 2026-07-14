import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Cadastro cadastro = new Cadastro();

        int opcao = 0;

        while (opcao != 3) {

            System.out.println("\n===== SISTEMA DE PRODUTOS =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();

            if (opcao == 1) {

                entrada.nextLine();

                System.out.print("Nome do produto: ");
                String nome = entrada.nextLine();

                System.out.print("Preço: ");
                double preco = entrada.nextDouble();

                System.out.print("Quantidade: ");
                int quantidade = entrada.nextInt();

                Produto produto = new Produto(nome, preco, quantidade);

                cadastro.adicionarProduto(produto);

                System.out.println("Produto cadastrado!");

            } else if (opcao == 2) {

                cadastro.listarProdutos();

            } else if (opcao == 3) {

                System.out.println("Sistema encerrado.");

            } else {

                System.out.println("Opção inválida.");

            }
        }

        entrada.close();
    }
}