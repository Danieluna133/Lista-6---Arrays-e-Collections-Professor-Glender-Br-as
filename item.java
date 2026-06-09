public class Item {
    private Produto produto;
    private int quantidade;
    private double valorTotalItem;

    public Item(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.calcularValorTotal();
    }

    private void calcularValorTotal() {
        this.valorTotalItem = this.produto.getPreco() * this.quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        this.calcularValorTotal();
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        this.calcularValorTotal();
    }

    public double getValorTotalItem() {
        return valorTotalItem;
    }
}