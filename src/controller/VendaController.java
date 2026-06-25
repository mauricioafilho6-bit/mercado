package controller;

import model.*;
import service.CaixaService;
import java.util.ArrayList;

public class VendaController {

    private ArrayList<Produto> produtos;
    private Venda vendaAtual;
    private CaixaService caixa;

    public VendaController() {
        produtos = new ArrayList<>();
        caixa = new CaixaService();
        carregarProdutosPadrao();
    }

    private void carregarProdutosPadrao() {
        produtos.add(new Produto(1, "Refrigerante", 7.50, 20));
        produtos.add(new Produto(2, "Chocolate", 4.00, 35));
        produtos.add(new Produto(3, "Agua", 2.50, 50));
        produtos.add(new Produto(4, "Salgadinho", 6.00, 15));
        produtos.add(new Produto(5, "Biscoito", 3.00, 25));
    }

    public void cadastrarProduto(int codigo, String nome, double preco, int estoque) {
        produtos.add(new Produto(codigo, nome, preco, estoque));
    }

    public Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) return p;
        }
        return null;
    }

    public ArrayList<Produto> pesquisarProduto(String nome) {
        ArrayList<Produto> resultado = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public ArrayList<Produto> listarProdutos() {
        return produtos;
    }

    public void novaVenda() {
        vendaAtual = new Venda();
    }

    public boolean adicionarItem(int codigo, int quantidade) {
        Produto p = buscarProduto(codigo);
        if (p == null || p.getEstoque() < quantidade) return false;
        vendaAtual.adicionarItem(new ItemVenda(p, quantidade));
        return true;
    }

    public double calcularTotal() {
        return vendaAtual.calcularTotal();
    }

    public double calcularTroco(double valorPago) {
        return caixa.calcularTroco(valorPago, vendaAtual.calcularTotal());
    }

    public String emitirNotaFiscal() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("           NOTA FISCAL\n");
        sb.append("========================================\n\n");

        for (ItemVenda item : vendaAtual.getItens()) {
            Produto p = item.getProduto();
            sb.append(String.format("%-20s x%d  R$ %.2f\n", p.getNome(), item.getQuantidade(), item.getSubtotal()));
            p.baixarEstoque(item.getQuantidade());
        }

        sb.append("\n----------------------------------------\n");
        sb.append(String.format("TOTAL: R$ %.2f\n", vendaAtual.calcularTotal()));
        sb.append("========================================\n");
        sb.append("Obrigado pela preferencia!\n");
        return sb.toString();
    }

    public Venda getVendaAtual() { return vendaAtual; }
}
