import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Item> itens = new ArrayList<>();
    private TipoDePagamento pagamento;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new Item(produto, quantidade));
        produto.reduzirEstoque(quantidade);
    }

    public void setPagamento(TipoDePagamento pagamento) {
        this.pagamento = pagamento;
    }

    public double getTotal() {
        return itens.stream().mapToDouble(Item::getSubtotal).sum();
    }

    public void exibirResumo() {
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Itens:");
        for (Item i : itens) {
            System.out.println("- " + i.getProduto().getDescricao() + " x" + i.getQuantidade() +
                               " = R$ " + i.getSubtotal());
        }
        System.out.println("Total: R$ " + getTotal());
        System.out.println("Pagamento: " + pagamento);
    }
}
