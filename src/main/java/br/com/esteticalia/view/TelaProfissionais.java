package br.com.esteticalia.view;

import br.com.esteticalia.dao.ProfissionalDAO;
import br.com.esteticalia.model.Profissional;
import br.com.esteticalia.util.CoresProjeto;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TelaProfissionais extends JFrame {

    private JTable tabela;
    private JPanel painelCorpo;
    private DefaultTableModel modeloTabela;
    private JTextField txtBuscar;

    private List<Profissional> listaProfissionaisBanco = new ArrayList<>();

    public TelaProfissionais(String usuario) {

        setTitle("Estética Lia - Gestão de Profissionais");
        setSize(1024, 768);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // --- MENU LATERAL ---
        // Passando "Profissionais" como terceiro parâmetro para destacar a opção ativa
        MenuLateral menuLateral = new MenuLateral(this, usuario, "Profissionais");
        add(menuLateral);

        menuLateral.mostrarNovoProfissional(true);
        menuLateral.mostrarEditarComissao(true);
        menuLateral.mostrarAlterarStatus(true);

        menuLateral.setAcaoNovoProfissional(
                e -> abrirDialogoNovoProfissional()
        );

        menuLateral.getBtnEditarComissao()
                .addActionListener(e
                        -> abrirDialogoEditarComissao());

        menuLateral.getBtnAlterarStatus()
                .addActionListener(e
                        -> alterarStatusProfissional());

        // Painel corpo
        painelCorpo = new JPanel(null);
        painelCorpo.setBounds(180, 0, 844, 768);
        painelCorpo.setBackground(Color.WHITE);
        add(painelCorpo);
        
        // Cabeçalho Superior do Corpo
        JPanel cabecalhoCorpo = new JPanel();
        cabecalhoCorpo.setBounds(0, 0, 844, 45);
        cabecalhoCorpo.setBackground(CoresProjeto.CINZA); 
        cabecalhoCorpo.setBorder(BorderFactory.createLineBorder(CoresProjeto.ROSA, 1));
        painelCorpo.add(cabecalhoCorpo);

        // Título Centralizado
        JLabel titulo = new JLabel("Cadastros e Profissionais");
        titulo.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 28));
        titulo.setForeground(CoresProjeto.BORDO);
        titulo.setBounds(210, 65, 450, 40);
        painelCorpo.add(titulo);

        // Label Buscar
        JLabel lblBuscar = new JLabel("Buscar profissional:");
        lblBuscar.setBounds(32, 125, 180, 25);
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBuscar.setForeground(CoresProjeto.BORDO);
        painelCorpo.add(lblBuscar);

        // Campo de busca
        txtBuscar = new JTextField();
        txtBuscar.setToolTipText("Buscar por nome, sobrenome, CPF ou especialidade");
        txtBuscar.setBounds(200, 123, 400, 28);
        estilizarCampoTexto(txtBuscar);
        painelCorpo.add(txtBuscar);

        criarTabela();

        txtBuscar.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {

                String textoBusca = txtBuscar.getText().trim();

                ProfissionalDAO profissionalDAO = new ProfissionalDAO();

                List<Profissional> profissionaisEncontrados
                        = profissionalDAO.buscar(textoBusca);

                modeloTabela.setRowCount(0);

                for (Profissional prof : profissionaisEncontrados) {

                    modeloTabela.addRow(new Object[]{
                        prof.getId_profissional(),
                        prof.getNome_prof(),
                        prof.getSobrenome_prof(),
                        prof.getCpf_prof(),
                        prof.getEspecialidade_prof(),
                        String.format("%.0f%%", prof.getPercentual_comissao()),
                        prof.getStatus_prof()
                    });
                }
            }
        });

        setVisible(true);

        txtBuscar.requestFocusInWindow();

    }

    private void carregarProfissionaisDoBanco() {

        ProfissionalDAO profissionalDAO = new ProfissionalDAO();

        listaProfissionaisBanco = profissionalDAO.listarTodos();

    }

    private void criarTabela() {

        // Colunas
        String[] colunas = {
            "ID",
            "Nome",
            "Sobrenome",
            "CPF",
            "Especialidade",
            "Comissão (%)",
            "Status"
        };

        modeloTabela = new DefaultTableModel(colunas, 0);

        // Tabela
        tabela = new JTable(modeloTabela);
        estilizarTabela(tabela);
        

        // Renderer centralizado das células
        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        centralizado.setBackground(CoresProjeto.CINZA);
        centralizado.setOpaque(true);

        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

        // Ajuste proporcional para caber perfeitamente na tela
        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
        tabela.getColumnModel().getColumn(1).setPreferredWidth(110); // Nome
        tabela.getColumnModel().getColumn(2).setPreferredWidth(110); // Sobrenome
        tabela.getColumnModel().getColumn(3).setPreferredWidth(110); // CPF
        tabela.getColumnModel().getColumn(4).setPreferredWidth(260); // Especialidade (mais larga)
        tabela.getColumnModel().getColumn(5).setPreferredWidth(75);  // Comissão (%)
        tabela.getColumnModel().getColumn(6).setPreferredWidth(75);  // Status
        
        // Centralização
        tabela.getColumnModel().getColumn(0).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(1).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(2).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(3).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(4).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(5).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(6).setCellRenderer(centralizado);

        // Scroll
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(32, 165, 780, 550);
        scroll.getViewport().setBackground(CoresProjeto.CINZA);
        scroll.getViewport().setOpaque(true);
        scroll.getViewport().setBackground(CoresProjeto.CINZA);
        scroll.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));

        painelCorpo.add(scroll);

        carregarProfissionaisDoBanco();

        atualizarTabela();

    }

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Profissional prof : listaProfissionaisBanco) {

            modeloTabela.addRow(new Object[]{
                prof.getId_profissional(),
                prof.getNome_prof(),
                prof.getSobrenome_prof(),
                prof.getCpf_prof(),
                prof.getEspecialidade_prof(),
                prof.getPercentual_comissao() + "%",
                prof.getStatus_prof()
            });
        }

    }

    // --- MÉTODOS DE ESTILIZAÇÃO VISUAL ---
    private void estilizarCampoTexto(JTextField campo) {
        campo.setBackground(CoresProjeto.ROSA_SUAVE);
        campo.setForeground(CoresProjeto.BORDO);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createLineBorder(CoresProjeto.ROSA, 1));
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setFillsViewportHeight(true);
        tabela.setBackground(Color.WHITE);
        tabela.setRowHeight(26);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setForeground(CoresProjeto.BORDO);
        
        // --- ATIVAR LINHAS DIVISÓRIAS DO CORPO ---
        tabela.setShowGrid(true);
        tabela.setGridColor(CoresProjeto.BORDO);
        
        // --- CABEÇALHO PADRONIZADO ---
        tabela.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                
                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setFont(new Font("Segoe UI", Font.BOLD, 12));
                
                // Cores padronizadas com o projeto
                label.setBackground(CoresProjeto.CINZA); // Ou new Color(230, 230, 230) se preferir o cinza
                label.setForeground(CoresProjeto.BORDO);
                
                // Bordas em todas as células para manter as divisórias verticais
                label.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, CoresProjeto.BORDO));
                
                return label;
            }
        });
        
        tabela.getTableHeader().setReorderingAllowed(false);
    }

    // MÉTODOS DE DIÁLOGO E LÓGICA DE NEGÓCIO
    private void abrirDialogoNovoProfissional() {

        JDialog dialog = new JDialog(this,
                "Novo Profissional", true);
        dialog.setSize(400, 350);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(this);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(20, 20, 100, 25);
        JTextField txtNome = new JTextField();
        txtNome.setBounds(120, 20, 200, 25);

        JLabel lblSobrenome = new JLabel("Sobrenome");
        lblSobrenome.setBounds(20, 60, 100, 25);
        JTextField txtSobrenome = new JTextField();
        txtSobrenome.setBounds(120, 60, 200, 25);

        JLabel lblCPF = new JLabel("CPF");
        lblCPF.setBounds(20, 100, 100, 25);
        JTextField txtCPF = new JTextField();
        txtCPF.setBounds(120, 100, 200, 25);

        txtCPF.addKeyListener(new KeyAdapter() {

            @Override
            public void keyTyped(KeyEvent e) {

                char c = e.getKeyChar();

                if (!Character.isDigit(c)) {
                    e.consume();
                }

                if (txtCPF.getText().length() >= 11) {
                    e.consume();
                }
            }

        });

        JLabel lblEspecialidade = new JLabel("Especialidade");
        lblEspecialidade.setBounds(20, 140, 100, 25);
        JTextField txtEspecialidade = new JTextField();
        txtEspecialidade.setBounds(120, 140, 200, 25);

        JLabel lblComissao = new JLabel("Comissão");
        lblComissao.setBounds(20, 180, 100, 25);
        JTextField txtComissao = new JTextField();
        txtComissao.setBounds(120, 180, 200, 25);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(130, 230, 120, 30);

        btnSalvar.addActionListener(e -> {

            String nome
                    = txtNome.getText().trim();
            String sobrenome
                    = txtSobrenome.getText().trim();
            String cpf
                    = txtCPF.getText().trim();
            String especialidade
                    = txtEspecialidade.getText().trim();
            String comissaoTexto
                    = txtComissao.getText().trim();

            if (nome.isEmpty() || sobrenome.isEmpty() || cpf.isEmpty() || especialidade.isEmpty() || comissaoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Todos os campos são obrigatórios. Por favor, preencha todo o formulário! ",
                        "Campos Incompletos",
                        JOptionPane.WARNING_MESSAGE
                );
                return;

            }

            if (cpfJaExiste(cpf)) {

                JOptionPane.showMessageDialog(
                        null,
                        "CPF já cadastrado no sistema.",
                        "Cadastro duplicado",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            try {

                double comissao
                        = Double.parseDouble(txtComissao.getText());

                Profissional novoProf = new Profissional(
                        nome,
                        sobrenome,
                        cpf,
                        especialidade,
                        comissao,
                        "Ativa"
                );

                ProfissionalDAO profissionalDAO = new ProfissionalDAO();

                profissionalDAO.inserir(novoProf);

                carregarProfissionaisDoBanco();

                atualizarTabela();

                JOptionPane.showMessageDialog(
                        null,
                        "Profissional cadastrada com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dialog.dispose();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números na comissão.\nExemplo: 50",
                        "Valor inválido",
                        JOptionPane.WARNING_MESSAGE
                );

            }

        });

        dialog.add(lblNome);
        dialog.add(txtNome);

        dialog.add(lblSobrenome);
        dialog.add(txtSobrenome);

        dialog.add(lblCPF);
        dialog.add(txtCPF);

        dialog.add(lblEspecialidade);
        dialog.add(txtEspecialidade);

        dialog.add(lblComissao);
        dialog.add(txtComissao);

        dialog.add(btnSalvar);

        dialog.setVisible(true);

    }

    private void abrirDialogoEditarComissao() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um profissional");
            return;
        }

        String ComissaoAtual = modeloTabela.getValueAt(linha,
                5).toString();

        JDialog dialog = new JDialog(this,
                "Editar Comissão", true);
        dialog.setSize(300, 200);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(this);

        JLabel lblComissao = new JLabel("Nova Comissão:");
        lblComissao.setBounds(20, 30, 120, 25);

        JTextField txtComissao = new JTextField(ComissaoAtual.replace("%", ""));
        txtComissao.setBounds(140, 30, 100, 25);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(80, 80, 120, 30);

        btnSalvar.addActionListener(e -> {
            String nova = txtComissao.getText();

            try {

                double novaComissao
                        = Double.parseDouble(nova);

                int idProfissional = Integer.parseInt(
                        modeloTabela.getValueAt(linha, 0).toString());

                ProfissionalDAO profissionalDAO = new ProfissionalDAO();

                profissionalDAO.atualizarComissao(idProfissional, novaComissao);

                carregarProfissionaisDoBanco();

                atualizarTabela();

                dialog.dispose();

                JOptionPane.showMessageDialog(
                        null,
                        "Comissão atualizada com sucesso!"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números. \nExemplo: 50",
                        "Valor inválido",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        });

        dialog.add(lblComissao);
        dialog.add(txtComissao);
        dialog.add(btnSalvar);

        dialog.setVisible(true);

    }

    public boolean cpfJaExiste(String cpf) {

        ProfissionalDAO profissionalDAO = new ProfissionalDAO();

        return profissionalDAO.cpfExiste(cpf);
    }

    private void alterarStatusProfissional() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                    null, "Selecione uma profissional"
            );

            return;
        }

        int idProfissional = Integer.parseInt(
                modeloTabela.getValueAt(linha, 0).toString()
        );

        String nomeProfissional
                = modeloTabela.getValueAt(linha, 1).toString()
                + " "
                + modeloTabela.getValueAt(linha, 2).toString();

        String statusAtual
                = modeloTabela.getValueAt(linha, 6).toString();

        String[] statusDisponiveis = {
            "Ativa",
            "Férias",
            "Licença",
            "Desligada"
        };

        String novoStatus = (String) JOptionPane.showInputDialog(
                this,
                "Selecione o novo status da profissional:",
                "Alterar Status - " + nomeProfissional,
                JOptionPane.QUESTION_MESSAGE,
                null,
                statusDisponiveis,
                statusAtual
        );

        if (novoStatus == null) {
            return;
        }

        if (novoStatus.equals(statusAtual)) {

            JOptionPane.showMessageDialog(
                    this,
                    "O status selecionado já é o status atual.",
                    "Status",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;

        }

        ProfissionalDAO profissionalDAO = new ProfissionalDAO();

        profissionalDAO.atualizarStatus(idProfissional, novoStatus);

        carregarProfissionaisDoBanco();

        atualizarTabela();

        JOptionPane.showMessageDialog(this,
                "Status da profissional atualizado com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);

    }
}