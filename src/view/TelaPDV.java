package view;

import controller.VendaController;
import model.Produto;
import model.ItemVenda;

import javax.swing.*;
import java.awt.*;

public class TelaPDV extends JFrame {

    private VendaController controller;

    private JTextField txtCodProd, txtNomeProd, txtPrecoProd, txtEstoqueProd;
    private JTextField txtPesquisa;
    private JTextArea areaProdutos, areaCarrinho;
    private JTextField txtCodVenda, txtQtdVenda;
    private JLabel lblTotal;
    private JTextField txtValorPago, txtTroco;

    public TelaPDV() {
        controller = new VendaController();
        controller.novaVenda();

        setTitle("PDV - Frente de Loja");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---------- PAINEL PRODUTO (cadastro) ----------
        JPanel painelProduto = new JPanel(new GridLayout(5, 2, 8, 5));
        painelProduto.setBorder(BorderFactory.createTitledBorder("Cadastro de Produto"));

        painelProduto.add(new JLabel("Codigo:"));
        txtCodProd = new JTextField(); painelProduto.add(txtCodProd);
        painelProduto.add(new JLabel("Nome:"));
        txtNomeProd = new JTextField(); painelProduto.add(txtNomeProd);
        painelProduto.add(new JLabel("Preco:"));
        txtPrecoProd = new JTextField(); painelProduto.add(txtPrecoProd);
        painelProduto.add(new JLabel("Estoque:"));
        txtEstoqueProd = new JTextField(); painelProduto.add(txtEstoqueProd);

        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.addActionListener(e -> cadastrarProduto());
        painelProduto.add(btnCadastrar);

        // Pesquisa
        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelPesquisa.setBorder(BorderFactory.createTitledBorder("Pesquisar Produto"));
        painelPesquisa.add(new JLabel("Nome:"));
        txtPesquisa = new JTextField(20);
        painelPesquisa.add(txtPesquisa);
        JButton btnPesquisar = new JButton("Pesquisar");
        btnPesquisar.addActionListener(e -> pesquisar());
        painelPesquisa.add(btnPesquisar);
        JButton btnListar = new JButton("Listar Todos");
        btnListar.addActionListener(e -> listarProdutos());
        painelPesquisa.add(btnListar);

        areaProdutos = new JTextArea(6, 40);
        areaProdutos.setEditable(false);
        JScrollPane scrollProd = new JScrollPane(areaProdutos);
        scrollProd.setBorder(BorderFactory.createTitledBorder("Produtos"));

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(painelProduto, BorderLayout.WEST);
        topo.add(painelPesquisa, BorderLayout.CENTER);
        topo.add(scrollProd, BorderLayout.SOUTH);

        // ---------- PAINEL VENDA ----------
        JPanel vendaForm = new JPanel(new GridLayout(2, 2, 8, 5));
        vendaForm.setBorder(BorderFactory.createTitledBorder("Adicionar ao Carrinho"));
        vendaForm.add(new JLabel("Codigo do Produto:"));
        txtCodVenda = new JTextField(); vendaForm.add(txtCodVenda);
        vendaForm.add(new JLabel("Quantidade:"));
        txtQtdVenda = new JTextField(); vendaForm.add(txtQtdVenda);

        JButton btnAdicionar = new JButton("Adicionar");
        btnAdicionar.addActionListener(e -> adicionarAoCarrinho());
        vendaForm.add(btnAdicionar);

        areaCarrinho = new JTextArea(8, 40);
        areaCarrinho.setEditable(false);
        JScrollPane scrollCarrinho = new JScrollPane(areaCarrinho);
        scrollCarrinho.setBorder(BorderFactory.createTitledBorder("Carrinho de Compras"));

        // ---------- PAINEL FINANCEIRO ----------
        JPanel financeiro = new JPanel(new GridLayout(3, 2, 8, 5));
        financeiro.setBorder(BorderFactory.createTitledBorder("Financeiro"));

        financeiro.add(new JLabel("Total:"));
        lblTotal = new JLabel("R$ 0,00");
        financeiro.add(lblTotal);
        financeiro.add(new JLabel("Valor Pago:"));
        txtValorPago = new JTextField(); financeiro.add(txtValorPago);
        financeiro.add(new JLabel("Troco:"));
        txtTroco = new JTextField(); txtTroco.setEditable(false);
        financeiro.add(txtTroco);

        JButton btnCalcular = new JButton("Calcular Troco");
        btnCalcular.addActionListener(e -> calcularTroco());
        financeiro.add(btnCalcular);

        // ---------- BOTOES ----------
        JPanel botoes = new JPanel(new FlowLayout());
        JButton btnNova = new JButton("Nova Venda");
        btnNova.addActionListener(e -> novaVenda());
        botoes.add(btnNova);

        JButton btnFinalizar = new JButton("Finalizar Venda");
        btnFinalizar.addActionListener(e -> finalizarVenda());
        botoes.add(btnFinalizar);

        JButton btnCancelar = new JButton("Cancelar Venda");
        btnCancelar.addActionListener(e -> cancelarVenda());
        botoes.add(btnCancelar);

        // Montagem
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.add(vendaForm, BorderLayout.NORTH);
        centro.add(scrollCarrinho, BorderLayout.CENTER);
        centro.add(financeiro, BorderLayout.SOUTH);

        JPanel sul = new JPanel(new BorderLayout());
        sul.add(botoes, BorderLayout.CENTER);

        add(topo, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(sul, BorderLayout.SOUTH);

        listarProdutos();
    }

    private void cadastrarProduto() {
        try {
            int cod = Integer.parseInt(txtCodProd.getText());
            String nome = txtNomeProd.getText().trim();
            double preco = Double.parseDouble(txtPrecoProd.getText());
            int estoque = Integer.parseInt(txtEstoqueProd.getText());
            controller.cadastrarProduto(cod, nome, preco, estoque);
            JOptionPane.showMessageDialog(this, "Produto cadastrado!");
            txtCodProd.setText(""); txtNomeProd.setText("");
            txtPrecoProd.setText(""); txtEstoqueProd.setText("");
            listarProdutos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite valores validos!");
        }
    }

    private void pesquisar() {
        areaProdutos.setText("");
        for (Produto p : controller.pesquisarProduto(txtPesquisa.getText().trim())) {
            areaProdutos.append(p + "\n");
        }
    }

    private void listarProdutos() {
        areaProdutos.setText("");
        for (Produto p : controller.listarProdutos()) {
            areaProdutos.append(p + "\n");
        }
    }

    private void adicionarAoCarrinho() {
        try {
            int cod = Integer.parseInt(txtCodVenda.getText());
            int qtd = Integer.parseInt(txtQtdVenda.getText());
            if (controller.adicionarItem(cod, qtd)) {
                atualizarCarrinho();
                txtCodVenda.setText("");
                txtQtdVenda.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Produto nao encontrado ou estoque insuficiente!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite valores validos!");
        }
    }

    private void atualizarCarrinho() {
        areaCarrinho.setText("");
        double total = 0;
        for (ItemVenda item : controller.getVendaAtual().getItens()) {
            areaCarrinho.append(item.getProduto().getNome() + " x" + item.getQuantidade() +
                    " = R$ " + String.format("%.2f", item.getSubtotal()) + "\n");
            total += item.getSubtotal();
        }
        lblTotal.setText("R$ " + String.format("%.2f", total));
    }

    private void calcularTroco() {
        try {
            double pago = Double.parseDouble(txtValorPago.getText());
            double total = controller.calcularTotal();
            double troco = controller.calcularTroco(pago);
            if (troco < 0) {
                JOptionPane.showMessageDialog(this, "Valor pago insuficiente!");
            } else {
                txtTroco.setText(String.format("R$ %.2f", troco));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite um valor valido!");
        }
    }

    private void finalizarVenda() {
        if (controller.getVendaAtual().getItens().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Carrinho vazio!");
            return;
        }

        String nota = controller.emitirNotaFiscal();

        JTextArea areaNota = new JTextArea(nota);
        areaNota.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaNota.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(areaNota), "Nota Fiscal", JOptionPane.PLAIN_MESSAGE);

        controller.novaVenda();
        areaCarrinho.setText("");
        lblTotal.setText("R$ 0,00");
        txtValorPago.setText("");
        txtTroco.setText("");
        listarProdutos();
    }

    private void novaVenda() {
        controller.novaVenda();
        areaCarrinho.setText("");
        lblTotal.setText("R$ 0,00");
        txtValorPago.setText("");
        txtTroco.setText("");
    }

    private void cancelarVenda() {
        int resp = JOptionPane.showConfirmDialog(this, "Cancelar venda atual?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) novaVenda();
    }
}
