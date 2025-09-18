public class Main {
    public static void main(String[] args) {
        // Criando produtos
        Produto arroz = new Produto(Descricao.ARROZ, 5.0, 100);
        Produto feijao = new Produto(Descricao.FEIJAO, 7.0, 50);

        // Cliente
        Cliente cliente = new Cliente("João", "12345678900");

        // Pedido
        Pedido pedido = new Pedido(cliente);
        pedido.adicionarItem(arroz, 2);
        pedido.adicionarItem(feijao, 1);

        // Pagamento
        pedido.setPagamento(TipoDePagamento.CARTAO);

        // Resumo
        pedido.exibirResumo();
    }
}
