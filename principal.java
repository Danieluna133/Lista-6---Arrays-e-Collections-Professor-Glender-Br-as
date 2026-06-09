import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Produto[] produtosDisponiveis = new Produto[3];
        produtosDisponiveis[0] = new Produto("Mouse Gamer", 101, 150.00);
        produtosDisponiveis[1] = new Produto("Teclado Mecânico", 102, 350.00);
        produtosDisponiveis[2] = new Produto("Monitor 24'", 103, 899.90);

        Fatura fatura = new Fatura();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Comprar");
            System.out.println("2. Ver Fatura");
            System.out.println("3. Encerrar Programa");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- PRODUTOS DISPONÍVEIS ---");
                    for (Produto p : produtosDisponiveis) {
                        System.out.printf("Código: %d | %s - R$ %.2f\n", p.getCodigo(), p.getNome(), p.getPreco());
                    }
                    
                    System.out.print("\nDigite o código do produto desejado: ");
                    int codigoEscolhido = scanner.nextInt();
                    
                    Produto produtoSelecionado = null;
                    for (Produto p : produtosDisponiveis) {
                        if (p.getCodigo() == codigoEscolhido) {
                            produtoSelecionado = p;
                            break;
                        }
                    }

                    if (produtoSelecionado != null) {
                        System.out.print("Digite a quantidade comprada: ");
                        int quantidade = scanner.nextInt();
                        
                        if (quantidade > 0) {
                            Item novoItem = new Item(produtoSelecionado, quantity);
                            fatura.adicionarItem(novoItem);
                            System.out.println("Item adicionado ao carrinho com sucesso!");
                        } else {
                            System.out.println("Quantidade inválida!");
                        }
                    } else {
                        System.out.println("Código de produto não encontrado.");
                    }
                    break;

                case 2:
                    fatura.exibirFatura();
                    break;

                case 3:
                    System.out.println("\nPrograma encerrado. Obrigado pelas compras!");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
                    break;
            }
        }
        
        scanner.close();
    }
}