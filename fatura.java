import java.util.ArrayList;

public class Fatura {
    private ArrayList<Item> itens;
    private double valorTotalFatura;

    public Fatura() {
        this.itens = new ArrayList<>();
        this.valorTotalFatura = 0.0;
    }

    public void adicionarItem(Item item) {
        this.itens.add(item);
        this.valorTotalFatura += item.getValorTotalItem();
    }

    public void exibirFatura() {
        if (itens.isEmpty()) {
            System.out.println("\nA fatura está vazia. Nenhum item comprado ainda.");
            return;
        }

        System.out.println("\n========= FATURA GERADA =========");
        for (Item item : itens) {
            System.out.printf("Produto: %s | Qtd: %d | Preço Un: R$ %.2f | Total Item: R$ %.2f\n",
                    item.getProduto().getNome(),
                    item.getQuantidade(),
                    item.getProduto().getPreco(),
                    item.getValorTotalItem());
        }
        System.out.println("---------------------------------");
        System.out.printf("VALOR FINAL DA FATURA: R$ %.2f\n", this.valorTotalFatura);
        System.out.println("=================================");
    }

    public ArrayList<Item> getItens() {
        return itens;
    }

    public double getValorTotalFatura() {
        return valorTotalFatura;
    }
}