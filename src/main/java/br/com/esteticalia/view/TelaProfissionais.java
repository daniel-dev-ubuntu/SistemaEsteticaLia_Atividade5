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

        // --- PAINEL PRINCIPAL ---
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

        JLabel titulo = new JLabel("Gestão de Profissionais e Comissões");
        titulo.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 28));
        titulo.setForeground(CoresProjeto.BORDO);
        titulo.setBounds(0, 55, 844, 40);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        painelCorpo.add(titulo);

        JLabel lblBuscar = new JLabel("Buscar profissional:");
        lblBuscar.setBounds(92, 125, 160, 30);
        lblBuscar.setHorizontalAlignment(SwingConstants.RIGHT);
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblBuscar.setForeground(CoresProjeto.BORDO);
        painelCorpo.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setToolTipText("Buscar por nome, sobrenome, CPF ou especialidade");
        txtBuscar.setBounds(262, 125, 280, 30);
        estilizarCampoTexto(txtBuscar);
        painelCorpo.add(txtBuscar);

        criarTabela();

        // --- BUSCA DINÂMICA EM TEMPO REAL ---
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

        String[] colunas = {
            "ID",
            "Nome",
            "Sobrenome",
            "CPF",
            "Especialidade",
            "Comissão",
            "Status"
        };

        modeloTabela = new DefaultTableModel(colunas, 0);

        tabela = new JTable(modeloTabela);
        estilizarTabela(tabela);

        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        centralizado.setBackground(CoresProjeto.CINZA);
        centralizado.setOpaque(true);

        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

        // Larguras proporcionais das colunas
        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
        tabela.getColumnModel().getColumn(1).setPreferredWidth(110); // Nome
        tabela.getColumnModel().getColumn(2).setPreferredWidth(110); // Sobrenome
        tabela.getColumnModel().getColumn(3).setPreferredWidth(110); // CPF
        tabela.getColumnModel().getColumn(4).setPreferredWidth(260); // Especialidade (mais larga)
        tabela.getColumnModel().getColumn(5).setPreferredWidth(75);  // Comissão 
        tabela.getColumnModel().getColumn(6).setPreferredWidth(75);  // Status

        tabela.getColumnModel().getColumn(0).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(1).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(2).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(3).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(4).setCellRenderer(centralizado);
        tabela.getColumnModel().getColumn(5).setCellRenderer(centralizado);       
        tabela.getColumnModel().getColumn(6).setCellRenderer(
                CoresProjeto.criarRendererStatusProfissional()
        );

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
                label.setBackground(CoresProjeto.CINZA);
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

        // Janela com dimensão expandida para 450x520 para acomodar os 8 campos com folga
        JDialog dialog = new JDialog(this, "Novo Profissional", true);
        dialog.setSize(450, 520);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(this);

        // Configurações padrão de alinhamento e dimensões
        int xLabel = 25;       // Margem esquerda dos rótulos
        int xCampo = 140;      // Margem esquerda dos campos de texto
        int larguraLabel = 110;// Largura fixa para os rótulos
        int larguraCampo = 250;// Largura padronizada para TODAS as caixas
        int altura = 26;       // Altura padronizada para os componentes
        int yInicial = 20;     // Posição Y da primeira linha
        int passoY = 40;       // Distância vertical entre cada linha

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(xLabel, yInicial, larguraLabel, altura);
        JTextField txtNome = new JTextField();
        txtNome.setBounds(xCampo, yInicial, larguraCampo, altura);

        int y2 = yInicial + passoY;
        JLabel lblSobrenome = new JLabel("Sobrenome");
        lblSobrenome.setBounds(xLabel, y2, larguraLabel, altura);
        JTextField txtSobrenome = new JTextField();
        txtSobrenome.setBounds(xCampo, y2, larguraCampo, altura);

        int y3 = y2 + passoY;
        JLabel lblEndereco = new JLabel("Endereço");
        lblEndereco.setBounds(xLabel, y3, larguraLabel, altura);
        JTextField txtEndereco = new JTextField();
        txtEndereco.setBounds(xCampo, y3, larguraCampo, altura);

        int y4 = y3 + passoY;
        JLabel lblFone = new JLabel("Telefone");
        lblFone.setBounds(xLabel, y4, larguraLabel, altura);
        JTextField txtFone = new JTextField();
        txtFone.setBounds(xCampo, y4, larguraCampo, altura);

        int y5 = y4 + passoY;
        JLabel lblEmail = new JLabel("E-mail");
        lblEmail.setBounds(xLabel, y5, larguraLabel, altura);
        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(xCampo, y5, larguraCampo, altura);

        int y6 = y5 + passoY;
        JLabel lblCPF = new JLabel("CPF");
        lblCPF.setBounds(xLabel, y6, larguraLabel, altura);
        JTextField txtCPF = new JTextField();
        txtCPF.setBounds(xCampo, y6, larguraCampo, altura);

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

        int y7 = y6 + passoY;
        JLabel lblEspecialidade = new JLabel("Especialidade");
        lblEspecialidade.setBounds(xLabel, y7, larguraLabel, altura);
        JTextField txtEspecialidade = new JTextField();
        txtEspecialidade.setBounds(xCampo, y7, larguraCampo, altura);

        int y8 = y7 + passoY;
        JLabel lblComissao = new JLabel("Comissão");
        lblComissao.setBounds(xLabel, y8, larguraLabel, altura);
        JTextField txtComissao = new JTextField();
        txtComissao.setBounds(xCampo, y8, larguraCampo, altura);

        int yBotao = y8 + 50;
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(160, yBotao, 120, 32);

        btnSalvar.addActionListener(e -> {

            String nome
                    = txtNome.getText().trim();
            String sobrenome
                    = txtSobrenome.getText().trim();
            String endereco
                    = txtEndereco.getText().trim();
            String fone
                    = txtFone.getText().trim();
            String email
                    = txtEmail.getText().trim();
            String cpf
                    = txtCPF.getText().trim();
            String especialidade
                    = txtEspecialidade.getText().trim();
            String comissaoTexto
                    = txtComissao.getText().trim();

            if (nome.isEmpty()
                    || sobrenome.isEmpty()
                    || endereco.isEmpty()
                    || fone.isEmpty()
                    || email.isEmpty()
                    || cpf.isEmpty()
                    || especialidade.isEmpty()
                    || comissaoTexto.isEmpty()) {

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

            if (emailJaExiste(email)) {
                JOptionPane.showMessageDialog(dialog,
                        "Este e-mail já está cadastrado para outro profissional.",
                        "E-mail duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {

                double comissao
                        = Double.parseDouble(txtComissao.getText());

                Profissional novoProf = new Profissional(
                        nome,
                        sobrenome,
                        endereco,
                        fone,
                        email,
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

        // --- ADICIONA OS COMPONENTES AO DIÁLOGO ---
        dialog.add(lblNome);
        dialog.add(txtNome);
        dialog.add(lblSobrenome);
        dialog.add(txtSobrenome);
        dialog.add(lblCPF);
        dialog.add(txtCPF);
        dialog.add(lblFone);
        dialog.add(txtFone);
        dialog.add(lblEmail);
        dialog.add(txtEmail);
        dialog.add(lblEndereco);
        dialog.add(txtEndereco);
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

    private boolean emailJaExiste(String email) {
        for (Profissional p : listaProfissionaisBanco) {
            if (p.getEmail_prof() != null && p.getEmail_prof().equalsIgnoreCase(email)) {
                return true; // Encontrou um e-mail idêntico
            }
        }
        return false; // E-mail livre para uso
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
