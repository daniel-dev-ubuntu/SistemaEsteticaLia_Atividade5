package br.com.esteticalia.view;

import br.com.esteticalia.dao.CaixaDAO;
import br.com.esteticalia.model.Caixa;
import br.com.esteticalia.util.CoresProjeto;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TelaCaixa extends JFrame {

    private JPanel painelCorpo;
    private DefaultTableModel modeloCaixa;
    private List<Caixa> listaCaixaBanco = new ArrayList<>();
    private JTextField txtBuscar;
    private JLabel lblEntradas;
    private JLabel lblSaidas;
    private JLabel lblSaldo;
    private JTextField txtDescricaoSaida;
    private JTextField txtValorSaida;
    private JButton btnRegistrarSaida;
    private JTable tabelaCaixa;
    private JLabel lblValorEntradas;
    private JLabel lblValorSaidas;
    private JLabel lblValorSaldo;

    public TelaCaixa(String usuario) {

        configurarJanela();

        MenuLateral menuLateral = new MenuLateral(this, usuario, "Caixa");
        add(menuLateral);

        criarEstrutura();

        menuLateral.mostrarNovoProfissional(false);
        menuLateral.mostrarEditarComissao(false);
        menuLateral.mostrarAlterarStatus(false);

        setVisible(true);
    }

    private void configurarJanela() {
        setTitle("Estética Lia - Caixa");
        setSize(1024, 768);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void criarEstrutura() {

        painelCorpo = new JPanel(null);
        painelCorpo.setBackground(Color.WHITE);
        painelCorpo.setBounds(180, 0, 844, 768);
        add(painelCorpo);

        // CABEÇALHO SUPERIOR DO CORPO (Cinza com contorno Rosa)
        JPanel cabecalhoCorpo = new JPanel();
        cabecalhoCorpo.setBounds(0, 0, 844, 45);
        cabecalhoCorpo.setBackground(CoresProjeto.CINZA); // Tom de cinza
        cabecalhoCorpo.setBorder(BorderFactory.createLineBorder(CoresProjeto.ROSA, 1)); // Contorno rosa
        painelCorpo.add(cabecalhoCorpo);

        // Título Centralizado
        JLabel lblTitulo = new JLabel("Gestão Financeira");
        lblTitulo.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 28));
        lblTitulo.setForeground(CoresProjeto.BORDO);
        lblTitulo.setBounds(0, 55, 780, 40); // Desceu de 20 para 65
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        painelCorpo.add(lblTitulo);

        // Label e Campo de Busca
        JLabel lblBuscar = new JLabel("Buscar movimentação:");
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblBuscar.setForeground(CoresProjeto.BORDO);
        lblBuscar.setBounds(52, 125, 190, 30); 
        lblBuscar.setHorizontalAlignment(SwingConstants.RIGHT);
        painelCorpo.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(252, 125, 280, 30); 
        estilizarCampoTexto(txtBuscar);
        painelCorpo.add(txtBuscar);

        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrarMovimentacoes();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrarMovimentacoes();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrarMovimentacoes();
            }
        });

        // Modelo da tabela
        modeloCaixa = new DefaultTableModel(
                new String[]{
                    "ID",
                    "Cliente",
                    "Serviço / Descrição",
                    "Profissional",
                    "Valor",
                    "Tipo",
                    "Data",
                    "Hora"
                }, 0
        );

        // Instância da Tabela
        tabelaCaixa = new JTable(modeloCaixa);
        tabelaCaixa.setFocusable(false);
        tabelaCaixa.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        estilizarTabela(tabelaCaixa);

        // Renderizadores de célula
        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        centralizado.setBackground(CoresProjeto.CINZA);
        centralizado.setOpaque(true);

        DefaultTableCellRenderer valorRenderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value != null) {
                    try {
                        double valor = Double.parseDouble(value.toString());
                        setText(String.format("R$ %.2f", valor).replace(".", ","));
                    } catch (NumberFormatException e) {
                        setText(value.toString());
                    }
                } else {
                    setText("");
                }
                setHorizontalAlignment(SwingConstants.CENTER);
            }
        };

        valorRenderer.setBackground(CoresProjeto.CINZA);
        valorRenderer.setOpaque(true);

        // Proporção e largura das colunas
        tabelaCaixa.getColumnModel().getColumn(0).setPreferredWidth(35);
        tabelaCaixa.getColumnModel().getColumn(1).setPreferredWidth(110);
        tabelaCaixa.getColumnModel().getColumn(2).setPreferredWidth(170);
        tabelaCaixa.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabelaCaixa.getColumnModel().getColumn(4).setPreferredWidth(95);
        tabelaCaixa.getColumnModel().getColumn(5).setPreferredWidth(75);
        tabelaCaixa.getColumnModel().getColumn(6).setPreferredWidth(85);
        tabelaCaixa.getColumnModel().getColumn(7).setPreferredWidth(65);

        for (int i = 0; i < 8; i++) {
            if (i != 4) {
                tabelaCaixa.getColumnModel().getColumn(i).setCellRenderer(centralizado);
            }
        }
        tabelaCaixa.getColumnModel().getColumn(4).setCellRenderer(valorRenderer);

        // Scroll da Tabela 
        JScrollPane scroll = new JScrollPane(tabelaCaixa);

        tabelaCaixa.setBackground(CoresProjeto.CINZA);
        scroll.getViewport().setOpaque(true);
        scroll.getViewport().setBackground(CoresProjeto.CINZA);

        scroll.setBounds(32, 165, 780, 362); 
        scroll.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));
        painelCorpo.add(scroll);

        // TOTAIS 
        lblEntradas = new JLabel("Entradas: R$");
        lblEntradas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblEntradas.setForeground(CoresProjeto.BORDO);
        lblEntradas.setBounds(32, 570, 98, 25);
        painelCorpo.add(lblEntradas);

        lblValorEntradas = new JLabel("0,00");
        lblValorEntradas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblValorEntradas.setForeground(CoresProjeto.ENTRADA_TEXTO);
        lblValorEntradas.setBounds(132, 570, 120, 25);
        painelCorpo.add(lblValorEntradas);

        lblSaidas = new JLabel("Saídas: R$");
        lblSaidas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSaidas.setForeground(CoresProjeto.BORDO);
        lblSaidas.setBounds(32, 600, 98, 25);
        painelCorpo.add(lblSaidas);

        lblValorSaidas = new JLabel("0,00");
        lblValorSaidas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblValorSaidas.setForeground(CoresProjeto.SAIDA_TEXTO);
        lblValorSaidas.setBounds(132, 600, 120, 25);
        painelCorpo.add(lblValorSaidas);

        lblSaldo = new JLabel("Saldo: R$");
        lblSaldo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblSaldo.setForeground(CoresProjeto.BORDO);
        lblSaldo.setBounds(32, 630, 92, 30);
        painelCorpo.add(lblSaldo);

        lblValorSaldo = new JLabel("0,00");
        lblValorSaldo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblValorSaldo.setForeground(CoresProjeto.SALDO_TEXTO);
        lblValorSaldo.setBounds(126, 630, 130, 30);
        painelCorpo.add(lblValorSaldo);

        // Lançamento de Saídas
        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDescricao.setForeground(CoresProjeto.BORDO);
        lblDescricao.setBounds(300, 570, 80, 25);
        painelCorpo.add(lblDescricao);

        txtDescricaoSaida = new JTextField();
        txtDescricaoSaida.setBounds(380, 568, 250, 28);
        estilizarCampoTexto(txtDescricaoSaida);
        painelCorpo.add(txtDescricaoSaida);

        JLabel lblValor = new JLabel("Valor:");
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblValor.setForeground(CoresProjeto.BORDO);
        lblValor.setBounds(300, 610, 80, 25);
        painelCorpo.add(lblValor);

        txtValorSaida = new JTextField();
        txtValorSaida.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtValorSaida.setBounds(380, 608, 120, 28);
        estilizarCampoTexto(txtValorSaida);
        painelCorpo.add(txtValorSaida);

        // Botão Registrar Saída
        btnRegistrarSaida = new JButton("Registrar Saída");
        btnRegistrarSaida.setBounds(515, 607, 150, 30);
        estilizarBotao(btnRegistrarSaida);

        painelCorpo.add(btnRegistrarSaida);

        btnRegistrarSaida.addActionListener(e -> registrarSaida());

        carregarCaixaDoBanco();
        carregarTabela();
    }

    private void registrarSaida() {

        String descricao = txtDescricaoSaida.getText().trim();
        double valor;

        try {
            valor = Double.parseDouble(txtValorSaida.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido.");
            return;
        }

        if (valor >= 1000) {
            JOptionPane.showMessageDialog(
                    this,
                    "Valor muito alto.\n\nUtilize o formato:\n25,50\n80\n150,75",
                    "Formato inválido",
                    JOptionPane.WARNING_MESSAGE
            );

            SwingUtilities.invokeLater(() -> {
                txtValorSaida.requestFocusInWindow();
                txtValorSaida.selectAll();
            });

            return;
        }

        Caixa caixa = new Caixa();
        caixa.setDescricao(descricao);
        caixa.setTipo_caixa("Saída");
        caixa.setValor_caixa(valor);

        CaixaDAO caixaDAO = new CaixaDAO();
        caixaDAO.inserir(caixa);

        carregarCaixaDoBanco();
        carregarTabela();

        txtBuscar.setText("");
        txtDescricaoSaida.setText("");
        txtValorSaida.setText("");
        txtDescricaoSaida.requestFocus();
    }

   private void atualizarResumoFinanceiro() {
        double totalEntradas = 0;
        double totalSaidas = 0;

        for (Caixa caixa : listaCaixaBanco) {
            if ("entrada".equalsIgnoreCase(caixa.getTipo_caixa())) {
                totalEntradas += caixa.getValor_caixa();
            } else {
                totalSaidas += caixa.getValor_caixa();
            }
        }

        double saldo = totalEntradas - totalSaidas;

        lblValorEntradas.setText(String.format("%.2f", totalEntradas).replace(".", ","));
        lblValorEntradas.setForeground(CoresProjeto.ENTRADA_TEXTO);

        lblValorSaidas.setText(String.format("%.2f", totalSaidas).replace(".", ","));
        lblValorSaidas.setForeground(CoresProjeto.SAIDA_TEXTO);

        if (saldo < 0) {
            lblValorSaldo.setText(String.format("-%.2f", Math.abs(saldo)).replace(".", ","));
            lblValorSaldo.setForeground(CoresProjeto.SAIDA_TEXTO);
        } else {
            lblValorSaldo.setText(String.format("%.2f", saldo).replace(".", ","));
            lblValorSaldo.setForeground(CoresProjeto.SALDO_TEXTO);
        }
    }

    private void carregarCaixaDoBanco() {
        CaixaDAO caixaDAO = new CaixaDAO();
        listaCaixaBanco = caixaDAO.listarTodos();
    }

// Preenche o modelo da tabela a partir de qualquer lista recebida (Banco ou Busca)
    private void preencherTabela(List<Caixa> lista) {
        modeloCaixa.setRowCount(0);

        for (Caixa caixa : lista) {
            modeloCaixa.addRow(new Object[]{
                caixa.getId_caixa(),
                caixa.getAgendamento() != null ? caixa.getAgendamento().getNomeCliente() : "",
                caixa.getDescricao(),
                caixa.getProfissional() != null ? caixa.getProfissional().getNome_prof() : "",
                caixa.getValor_caixa(),
                caixa.getTipo_caixa(),
                caixa.getAgendamento() != null && caixa.getAgendamento().getDataAgendamento() != null
                ? caixa.getAgendamento().getDataAgendamento() : "",
                caixa.getAgendamento() != null && caixa.getAgendamento().getHoraInicio() != null
                ? caixa.getAgendamento().getHoraInicio() : ""
            });
        }

        atualizarResumoFinanceiro();
    }

    private void carregarTabela() {
        CaixaDAO caixaDAO = new CaixaDAO();
        listaCaixaBanco = caixaDAO.listarTodos();
        preencherTabela(listaCaixaBanco);
    }

    private void filtrarMovimentacoes() {
        String buscar = txtBuscar.getText().trim();

        if (buscar.isEmpty()) {
            // Se a busca estiver vazia, recarrega a lista completa direto do banco
            carregarTabela();
        } else {
            // Busca no banco e usa o método preencherTabela
            CaixaDAO caixaDAO = new CaixaDAO();
            List<Caixa> resultados = caixaDAO.buscar(buscar);
            preencherTabela(resultados);
        }
    }

    // --- MÉTODOS DE ESTILIZAÇÃO VISUAL ---
    private void estilizarCampoTexto(JTextField campo) {
        campo.setBackground(CoresProjeto.ROSA_SUAVE);
        campo.setForeground(CoresProjeto.BORDO);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createLineBorder(CoresProjeto.ROSA, 1));
    }

    private void estilizarBotao(JButton btn) {
        btn.setBackground(CoresProjeto.ROSA); // Tom rosa padronizado do projeto
        btn.setForeground(CoresProjeto.BORDO);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setRowHeight(26);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setForeground(CoresProjeto.BORDO);
        tabela.setShowGrid(true);
        tabela.setGridColor(CoresProjeto.BORDO);

        tabela.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setFont(new Font("Segoe UI", Font.BOLD, 12));

                label.setBackground(CoresProjeto.CINZA);
                label.setForeground(CoresProjeto.BORDO);
                label.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, CoresProjeto.BORDO));

                return label;
            }
        });

        tabela.getTableHeader().setReorderingAllowed(false);
    }
}
