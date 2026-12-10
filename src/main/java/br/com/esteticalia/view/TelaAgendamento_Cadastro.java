package br.com.esteticalia.view;

import br.com.esteticalia.dao.AgendamentoDAO;
import br.com.esteticalia.dao.CaixaDAO;
import br.com.esteticalia.dao.ClienteDAO;
import br.com.esteticalia.dao.ProfissionalDAO;
import br.com.esteticalia.model.Agendamento;
import br.com.esteticalia.model.Caixa;
import br.com.esteticalia.model.Cliente;
import br.com.esteticalia.model.Profissional;
import br.com.esteticalia.model.Servico;
import br.com.esteticalia.model.ItemAgendamento;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.ArrayList;
import java.util.List;
import br.com.esteticalia.util.CoresProjeto;
import br.com.esteticalia.util.ResponsividadeLayout;
import java.awt.Color;

public class TelaAgendamento_Cadastro extends JFrame {

    private JLabel lblNome, lblSobrenome, lblFone, lblEmail, lblDataCad,
            lblServicos, lblBuscarTelefone, lblValorTotal;

    // Painéis
    private JPanel painelCabecalho, painelCorpo;

    // Campos
    private JTextField txtNome, txtSobrenome, txtFone, txtEmail, txtDataCad,
            txtBuscarTelefone, txtValorTotal;
    private JCheckBox chkFidelidade;
    private boolean cadastroCompleto = false;
    private boolean buscaPorEmail = false;

    // Combos
    private JComboBox<String> comboServicos;

    // Tabela
    private JTable tabelaAgendamentos;
    private DefaultTableModel modeloTabela;
    private JScrollPane scrollTabela;

    //criarFormulario
    private JButton btnAdicionar;
    private MenuLateral menuLateral;

    private Agendamento agendamentoAtual = null;

    private JLabel lblTituloTela;
    private Font fonteTituloBase;
    private Font fonteRotuloBase;
    private Font fonteCampoBase;
    private Font fonteBotaoBase;
    private Font fonteTabelaBase;
    private Font fonteCabecalhoTabelaBase;

    private void inicializarFontesBase() {
        if (lblTituloTela != null) {
            fonteTituloBase = lblTituloTela.getFont();
        }
        if (lblNome != null) {
            fonteRotuloBase = lblNome.getFont();
        }
        if (txtNome != null) {
            fonteCampoBase = txtNome.getFont();
        }
        if (btnAdicionar != null) {
            fonteBotaoBase = btnAdicionar.getFont();
        }
        if (tabelaAgendamentos != null) {
            fonteTabelaBase = tabelaAgendamentos.getFont();
            if (tabelaAgendamentos.getTableHeader() != null) {
                fonteCabecalhoTabelaBase = tabelaAgendamentos.getTableHeader().getFont();
            }
        }
    }

    private void escalarTelaAgendamento() {
        if (painelCorpo == null || fonteRotuloBase == null) {
            return;
        }

        double fator = Math.min(ResponsividadeLayout.calcularFatorEscala(painelCorpo, 844, 655), 1.25);

        if (lblTituloTela != null && fonteTituloBase != null) {
            ResponsividadeLayout.aplicarFonteEscalada(lblTituloTela, fonteTituloBase, fator, 26f);
        }

        JLabel[] rotulos = {
            lblNome, lblSobrenome, lblFone, lblEmail,
            lblDataCad, lblServicos, lblBuscarTelefone, lblValorTotal
        };
        for (JLabel rotulo : rotulos) {
            if (rotulo != null) {
                ResponsividadeLayout.aplicarFonteEscalada(rotulo, fonteRotuloBase, fator, 13f);
            }
        }

        if (chkFidelidade != null) {
            ResponsividadeLayout.aplicarFonteEscalada(chkFidelidade, fonteRotuloBase, fator, 13f);
        }

        JTextField[] campos = {
            txtNome, txtSobrenome, txtFone, txtEmail,
            txtDataCad, txtBuscarTelefone, txtValorTotal
        };
        for (JTextField campo : campos) {
            if (campo != null && fonteCampoBase != null) {
                ResponsividadeLayout.aplicarFonteEscalada(campo, fonteCampoBase, fator, 13f);
            }
        }

        if (comboServicos != null && fonteCampoBase != null) {
            ResponsividadeLayout.aplicarFonteEscalada(comboServicos, fonteCampoBase, fator, 13f);
        }

        if (btnAdicionar != null && fonteBotaoBase != null) {
            ResponsividadeLayout.aplicarFonteEscalada(btnAdicionar, fonteBotaoBase, fator, 12f);
        }

        if (tabelaAgendamentos != null) {
            if (fonteTabelaBase != null) {
                ResponsividadeLayout.aplicarFonteEscalada(tabelaAgendamentos, fonteTabelaBase, fator, 12f);
            }
            if (tabelaAgendamentos.getTableHeader() != null && fonteCabecalhoTabelaBase != null) {
                ResponsividadeLayout.aplicarFonteEscalada(
                        tabelaAgendamentos.getTableHeader(),
                        fonteCabecalhoTabelaBase,
                        fator,
                        12f
                );
            }
            tabelaAgendamentos.setRowHeight(Math.max(30, ResponsividadeLayout.escalar(34, fator)));
        }

        painelCorpo.revalidate();
        painelCorpo.repaint();
    }

    public TelaAgendamento_Cadastro(String usuario) {

        configurarJanela();
        criarEstruturaPrincipal();
        criarFormulario();
        criarTabela();
        inicializarFontesBase();
        configurarValidacoes();
        configurarMascaraData();
        configurarMascaraTelefone();
        configurarNavegacaoCampos();
        configurarMascaraBuscaTelefone();

        this.menuLateral = new MenuLateral(this, usuario, "Agendamentos");
        add(this.menuLateral, BorderLayout.WEST);

        this.menuLateral.mostrarNovoProfissional(false);
        this.menuLateral.mostrarEditarComissao(false);
        this.menuLateral.mostrarAlterarStatus(true);

        this.menuLateral.getBtnAlterarStatus().addActionListener(e -> {
            String telefone = JOptionPane.showInputDialog(
                    this,
                    "Digite o telefone da cliente:"
            );

            if (telefone == null || telefone.trim().isEmpty()) {
                return;
            }

            telefone = telefone.replaceAll("[^0-9]", "");

            AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

            List<Agendamento> lista
                    = agendamentoDAO.buscarAgendamentosPorTelefone(telefone);

            List<Agendamento> pendentes = new ArrayList<>();

            for (Agendamento a : lista) {

                if (a.getFoneCliente().equals(telefone)
                        && a.getStatusPagamento().equalsIgnoreCase("pendente")) {

                    pendentes.add(a);
                }
            }

            if (pendentes.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum agendamento pendente encontrado."
                );

                return;
            }

            String[] opcoes = new String[pendentes.size()];

            for (int i = 0; i < pendentes.size(); i++) {

                Agendamento a = pendentes.get(i);

                opcoes[i]
                        = a.getDataAgendamento()
                        + " - "
                        + a.getHoraInicio();

            }

            String escolha = (String) JOptionPane.showInputDialog(
                    this,
                    "Selecione o agendamento:",
                    "Alterar Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (escolha == null) {
                return;

            }

            Agendamento selecionado = null;

            for (int i = 0; i < opcoes.length; i++) {

                if (opcoes[i].equals(escolha)) {

                    selecionado = pendentes.get(i);
                    break;
                }
            }

            if (selecionado != null) {

                String[] opcoesStatus = {
                    "Marcar como Pago",
                    "Cancelar Agendamento"
                };

                int acao = JOptionPane.showOptionDialog(
                        this,
                        "O que deseja fazer com este agendamento?",
                        "Alterar Status",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        opcoesStatus,
                        opcoesStatus[0]
                );

                if (acao == 0) {

                    selecionado.setStatusPagamento("pago");

                    agendamentoDAO.atualizarStatus(selecionado);

                    adicionarAoCaixa();

                    atualizarTabela();

                    JOptionPane.showMessageDialog(
                            this,
                            "Status alterado para PAGO com sucesso!"
                    );

                } else if (acao == 1) {

                    selecionado.setStatusPagamento("cancelado");

                    agendamentoDAO.atualizarStatus(selecionado);

                    atualizarTabela();

                    JOptionPane.showMessageDialog(
                            this,
                            "Agendamento cancelado com sucesso!"
                    );

                }
            }

        });

        atualizarTabela();
        double fatorInicial = Math.min(ResponsividadeLayout.calcularFatorEscala(painelCorpo, 844, 655), 1.25);
        if (menuLateral != null) {
            menuLateral.aplicarEscala(fatorInicial);
        }
        posicionarFormulario();
        escalarTelaAgendamento();
        posicionarTabelaResponsiva();
        ResponsividadeLayout.exibirMaximizada(this);
        revalidate();
        repaint();

        EventQueue.invokeLater(() -> {
            txtNome.requestFocusInWindow();
        });

    }

    private void configurarJanela() {
        ResponsividadeLayout.configurarJanelaMaximizada(
                this,
                "Estética Lia - Gestão de Agendamentos",
                1024,
                700,
                JFrame.EXIT_ON_CLOSE
        );
    }

    private void criarEstruturaPrincipal() {
        painelCabecalho = new JPanel();
        painelCorpo = new JPanel();

        JPanel painelDireito = ResponsividadeLayout.criarPainelDireitoComCabecalho(
                painelCabecalho,
                painelCorpo,
                45,
                CoresProjeto.CINZA,
                CoresProjeto.ROSA,
                CoresProjeto.FUNDO_OFF_WHITE
        );

        add(painelDireito, BorderLayout.CENTER);
    }

    private void criarFormulario() {

        lblTituloTela = new JLabel("Cadastros e Agendamentos");
        lblTituloTela.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 30));
        lblTituloTela.setForeground(CoresProjeto.BORDO);
        lblTituloTela.setBounds(0, 28, 844, 40);
        lblTituloTela.setHorizontalAlignment(SwingConstants.CENTER);
        painelCorpo.add(lblTituloTela);

        painelCorpo.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int larguraUtil = ResponsividadeLayout.larguraUtil(painelCorpo);
                double fator = Math.min(ResponsividadeLayout.calcularFatorEscala(painelCorpo, 844, 655), 1.25);
                if (menuLateral != null) {
                    menuLateral.aplicarEscala(fator);
                }
                int yTitulo = Math.max(16, ResponsividadeLayout.escalar(24, fator));
                int alturaTitulo = Math.max(62, ResponsividadeLayout.escalar(72, fator));
                lblTituloTela.setBounds(0, yTitulo, larguraUtil, alturaTitulo);
                posicionarFormulario();
                escalarTelaAgendamento();
                posicionarTabelaResponsiva();

                System.out.println(
                        "fator: " + String.format("%.2f", fator)
                        + " | Corpo: " + painelCorpo.getWidth() + "x" + painelCorpo.getHeight()
                        + " | Menu: " + (menuLateral != null ? menuLateral.getWidth() : 0)
                        + " | Tabela: " + (scrollTabela != null ? scrollTabela.getWidth() + "x" + scrollTabela.getHeight() : "0x0")
                );
            }
        });

        int alturaCampo = 30;
        int larguraCampo = 280;
        int xEsq = 100;
        int xDir = 420;
        int yBase = 120;
        int gapY = 60;

        // Nome
        lblNome = label("Nome:", xEsq, yBase);
        painelCorpo.add(lblNome);
        txtNome = new JTextField();
        estilizarCampoTexto(txtNome);
        txtNome.setBounds(xEsq, yBase + 20, larguraCampo, alturaCampo);
        painelCorpo.add(txtNome);

        // Sobrenome
        lblSobrenome = label("Sobrenome:", xDir, yBase);
        painelCorpo.add(lblSobrenome);
        txtSobrenome = new JTextField();
        estilizarCampoTexto(txtSobrenome);
        txtSobrenome.setBounds(xDir, yBase + 20, larguraCampo, alturaCampo);
        painelCorpo.add(txtSobrenome);

        // Fone
        int y2 = yBase + gapY;

        lblFone = label("Fone:", xEsq, y2);
        painelCorpo.add(lblFone);
        txtFone = new JTextField();
        estilizarCampoTexto(txtFone);
        txtFone.setBounds(xEsq, y2 + 20, larguraCampo, alturaCampo);
        painelCorpo.add(txtFone);

        // Email
        lblEmail = label("E-mail:", xDir, y2);
        painelCorpo.add(lblEmail);
        txtEmail = new JTextField();
        estilizarCampoTexto(txtEmail);
        txtEmail.setBounds(xDir, y2 + 20, larguraCampo, alturaCampo);
        painelCorpo.add(txtEmail);

        // Data/Hora
        int y3 = y2 + gapY;

        lblDataCad = label("Data / Hora:", xEsq, y3);
        painelCorpo.add(lblDataCad);
        txtDataCad = new JTextField();
        estilizarCampoTexto(txtDataCad);
        txtDataCad.setBounds(xEsq, y3 + 20, larguraCampo, alturaCampo);
        txtDataCad.setToolTipText("Ex: 12/10/2025 14:30");
        painelCorpo.add(txtDataCad);

        // Serviços
        lblServicos = label("Serviços:", xDir, y3);
        painelCorpo.add(lblServicos);
        comboServicos = new JComboBox<>(new String[]{
            "Corte Clássico Feminino",
            "Corte Moderno Feminino",
            "Corte Afro",
            "Hidratação Afro",
            "Mechas",
            "Pintura Completa",
            "Relaxamento Capilar",
            "Manicure",
            "Pedicure",
            "Pé e Mão",
            "Alongamento de Unhas",
            "Limpeza Facial",
            "Buço",
            "Sobrancelha"
        });

        comboServicos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboServicos.setForeground(CoresProjeto.BORDO);
        comboServicos.setBackground(Color.WHITE);
        comboServicos.setBounds(xDir, y3 + 20, larguraCampo, alturaCampo);
        painelCorpo.add(comboServicos);

        btnAdicionar = new JButton("Adicionar Serviço +");
        btnAdicionar.setBounds(xDir + 50, y3 + 60, 180, 32);
        estilizarBotao(btnAdicionar);
        painelCorpo.add(btnAdicionar);

        int yBuscaBase = y3 + gapY + 40;
        int yBusca = yBuscaBase + 40;

        lblBuscarTelefone = label("Buscar Cliente por Telefone:", xEsq, yBusca);
        painelCorpo.add(lblBuscarTelefone);
        txtBuscarTelefone = new JTextField();
        estilizarCampoTexto(txtBuscarTelefone);
        txtBuscarTelefone.setBounds(xEsq, yBusca + 20, larguraCampo, alturaCampo);
        painelCorpo.add(txtBuscarTelefone);

        lblValorTotal = label("Total do Agendamento:", xDir, yBusca);
        painelCorpo.add(lblValorTotal);
        txtValorTotal = new JTextField();
        estilizarCampoTexto(txtValorTotal);
        txtValorTotal.setHorizontalAlignment(SwingConstants.CENTER);
        txtValorTotal.setBounds(xDir, yBusca + 20, larguraCampo, alturaCampo);
        txtValorTotal.setEditable(false);
        painelCorpo.add(txtValorTotal);

        chkFidelidade = new JCheckBox("Fidelidade");
        chkFidelidade.setBounds(360, yBusca + 65, 150, 25);
        chkFidelidade.setFont(new Font("Segoe UI", Font.BOLD, 13));
        chkFidelidade.setForeground(CoresProjeto.BORDO);
        chkFidelidade.setOpaque(false);// Mantém o fundo transparente

        painelCorpo.add(chkFidelidade);

        configurarBotaoAdicionar(btnAdicionar);
        posicionarFormulario();

    }

    // Métodos auxiliares para padronização visual conforme a Identidade Visual
    private JLabel label(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(CoresProjeto.BORDO);
        lbl.setBounds(x, y, 280, 20);
        return lbl;
    }

    private void estilizarBotao(JButton btn) {
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);

        btn.setBackground(CoresProjeto.ROSA);
        btn.setForeground(CoresProjeto.BORDO);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarCampoTexto(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setForeground(CoresProjeto.BORDO);
        campo.setBackground(CoresProjeto.ROSA_SUAVE);
        campo.setBorder(BorderFactory.createLineBorder(CoresProjeto.ROSA, 1));
    }

    private void moverFoco(KeyEvent e, JComponent destino) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER
                || e.getKeyCode() == KeyEvent.VK_DOWN
                || e.getKeyCode() == KeyEvent.VK_RIGHT) {

            e.consume();
            EventQueue.invokeLater(destino::requestFocusInWindow);
        }
    }

    private void configurarNavegacaoCampos() {

        txtNome.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_UP
                        || e.getKeyCode() == KeyEvent.VK_LEFT) {

                    e.consume();

                    return;
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER
                        || e.getKeyCode() == KeyEvent.VK_DOWN
                        || e.getKeyCode() == KeyEvent.VK_RIGHT) {

                    if (txtNome.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Informe o nome da cliente.",
                                "Campo obrigatório",
                                JOptionPane.WARNING_MESSAGE
                        );

                        e.consume();

                        return;
                    }

                    moverFoco(e, txtSobrenome);

                }
            }
        });

        txtSobrenome.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_UP
                        || e.getKeyCode() == KeyEvent.VK_LEFT) {

                    e.consume();
                    txtNome.requestFocusInWindow();
                    return;
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER
                        || e.getKeyCode() == KeyEvent.VK_DOWN
                        || e.getKeyCode() == KeyEvent.VK_RIGHT) {

                    if (txtSobrenome.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Informe o sobrenome da cliente.",
                                "Campo obrigatório",
                                JOptionPane.WARNING_MESSAGE
                        );

                        e.consume();
                        txtSobrenome.requestFocusInWindow();
                        return;
                    }

                    int resp = JOptionPane.showConfirmDialog(
                            null,
                            "Deseja realizar o cadastro completo da cliente?",
                            "Cadastro",
                            JOptionPane.YES_NO_OPTION
                    );

                    cadastroCompleto = (resp == JOptionPane.YES_OPTION);

                    e.consume();

                    EventQueue.invokeLater(() -> txtFone.requestFocusInWindow());

                }
            }
        });

        txtFone.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_UP
                        || e.getKeyCode() == KeyEvent.VK_LEFT) {

                    e.consume();
                    txtSobrenome.requestFocusInWindow();
                    return;

                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER
                        || e.getKeyCode() == KeyEvent.VK_DOWN
                        || e.getKeyCode() == KeyEvent.VK_RIGHT) {

                    String telefone = txtFone.getText();

                    if (!validarTelefone(telefone)) {
                        e.consume();
                        txtFone.requestFocusInWindow();
                        return;
                    }

                    if (cadastroCompleto) {
                        moverFoco(e, txtEmail);

                    } else {
                        moverFoco(e, txtDataCad);
                    }

                }

            }

        });

        txtDataCad.setToolTipText("Digite apenas números - EX: 120920251430");
        txtDataCad.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_UP
                        || e.getKeyCode() == KeyEvent.VK_LEFT) {

                    e.consume();

                    if (cadastroCompleto) {
                        txtEmail.requestFocusInWindow();
                    } else {
                        txtFone.requestFocusInWindow();

                    }
                    return;

                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER
                        || e.getKeyCode() == KeyEvent.VK_DOWN
                        || e.getKeyCode() == KeyEvent.VK_RIGHT) {

                    String texto = txtDataCad.getText().trim();

                    if (!texto.matches("\\d{2}/\\d{2}/\\d{4}\\s\\d{2}:\\d{2}")) {

                        JOptionPane.showMessageDialog(null,
                                "Informe a data e hora completo.\nExemplo: 12/09/2025 14:30",
                                "Data/Hora inválida",
                                JOptionPane.WARNING_MESSAGE
                        );
                        e.consume();
                        EventQueue.invokeLater(() -> {
                            txtDataCad.requestFocusInWindow();
                            txtDataCad.selectAll();
                        });
                        return;

                    }

                    try {

                        String[] p = texto.split(" ");

                        DateTimeFormatter fData = DateTimeFormatter
                                .ofPattern("dd/MM/uuuu")
                                .withResolverStyle(java.time.format.ResolverStyle.STRICT);

                        DateTimeFormatter fHora
                                = DateTimeFormatter.ofPattern("HH:mm");

                        LocalDate.parse(p[0], fData);
                        LocalTime.parse(p[1], fHora);

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Data ou hora inválida!\n\n"
                                + "Verifique:\n"
                                + "- Dia válido para o mês\n"
                                + "- Formato correto: 28/02/2026 14:30",
                                "Erro de Data",
                                JOptionPane.WARNING_MESSAGE
                        );

                        e.consume();

                        EventQueue.invokeLater(() -> {
                            txtDataCad.requestFocusInWindow();
                            txtDataCad.selectAll();
                        });

                        return;
                    }

                    moverFoco(e, comboServicos);

                }

            }
        });

        txtBuscarTelefone.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    String telefone = txtBuscarTelefone.getText().replaceAll("[^0-9]", "");

                    if (telefone.length() != 11) {
                        JOptionPane.showMessageDialog(null,
                                "Telefone incompleto.\nDigite um telefone válido com 11 números.",
                                "Erro",
                                JOptionPane.WARNING_MESSAGE
                        );
                        txtBuscarTelefone.requestFocusInWindow();
                        return;
                    }

                    AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

                    List<Agendamento> lista
                            = agendamentoDAO.buscarAgendamentosPorTelefone(telefone);

                    boolean encontrado = !lista.isEmpty();
                    StringBuilder resumo = new StringBuilder();

                    double totalGeral = 0;

                    for (Agendamento a : lista) {

                        if (a.getFoneCliente().equals(telefone)) {

                            encontrado = true;

                            resumo.append("Cliente: ")
                                    .append(a.getNomeCliente())
                                    .append("\nStatus: ")
                                    .append(a.getStatusPagamento())
                                    .append("\nData: ")
                                    .append(a.getDataAgendamento())
                                    .append(" ")
                                    .append(a.getHoraInicio())
                                    .append("\n\nServiços:\n");

                            for (ItemAgendamento item : a.getItens()) {

                                Servico s = item.getServico();

                                resumo.append("* ")
                                        .append(s.getNome_servico())
                                        .append(" - R$ ")
                                        .append(String.format("%.2f", s.getValor_servico()))
                                        .append("\n");

                                if ("pago".equals(a.getStatusPagamento())) {
                                    totalGeral += s.getValor_servico();

                                }

                            }

                            resumo.append("\n--------------------------\n");

                        }
                    }

                    if (encontrado) {

                        resumo.append("TOTAL GERAL: R$ ")
                                .append(String.format("%.2f", totalGeral));

                        JOptionPane.showMessageDialog(null,
                                resumo.toString(),
                                "Resumo/Serviços",
                                JOptionPane.INFORMATION_MESSAGE);
                    }

                    txtBuscarTelefone.setText("");

                    EventQueue.invokeLater(() -> {
                        txtNome.requestFocusInWindow();
                    });

                    if (!encontrado) {
                        JOptionPane.showMessageDialog(
                                null, "Nenhum agendamento encontrado para este telefone.",
                                "Busca",
                                JOptionPane.WARNING_MESSAGE);
                    }

                    txtBuscarTelefone.setText("");

                    EventQueue.invokeLater(() -> {
                        txtNome.requestFocusInWindow();
                    });

                }
            }

        });

    }

    private void configurarValidacoes() {

        txtEmail.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {

                buscaPorEmail = true;

                txtEmail.selectAll();
            }

            @Override
            public void focusLost(FocusEvent e) {
                buscaPorEmail = false;
            }
        });

        txtEmail.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_UP
                        || e.getKeyCode() == KeyEvent.VK_LEFT) {

                    e.consume();
                    foco(txtFone);
                    return;
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER
                        || e.getKeyCode() == KeyEvent.VK_DOWN
                        || e.getKeyCode() == KeyEvent.VK_RIGHT) {

                    e.consume();

                    String email = txtEmail.getText().trim().toLowerCase();

                    if (buscaPorEmail) {

                        if (!email.endsWith("@gmail.com")) {
                            JOptionPane.showMessageDialog(null, "Use um e-mail @gmail.com");
                            foco(txtEmail);
                            return;
                        }

                        // Consulta diretamente do banco MySQL
                        ClienteDAO dao = new ClienteDAO();
                        Cliente cliente = dao.buscarPorEmail(email);

                        if (cliente != null) {

                            txtNome.setText(cliente.getNome_cliente());
                            txtSobrenome.setText(cliente.getSobrenome_cliente());
                            txtFone.setText(cliente.getFone_cliente());

                            JOptionPane.showMessageDialog(null, "Cliente encontrada!");
                        } else {
                            int resp = JOptionPane.showConfirmDialog(
                                    null,
                                    "Cliente não encontrada.\nDeseja realizar o cadastro?",
                                    "Busca por e-mail",
                                    JOptionPane.YES_NO_OPTION
                            );

                            cadastroCompleto = (resp == JOptionPane.YES_OPTION);
                        }

                        buscaPorEmail = false;
                        foco(txtDataCad);
                        return;

                    }

                    if (cadastroCompleto) {

                        if (!email.endsWith("@gmail.com")) {
                            JOptionPane.showMessageDialog(null, "Use um e-mail @gmail.com");
                            foco(txtEmail);
                        }
                    }
                    foco(txtDataCad);
                }
            }
        });
    }

    private void configurarMascaraTelefone() {

        ((AbstractDocument) txtFone.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {

                if (!text.matches("\\d*")) {
                    return;
                }

                String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder sb = new StringBuilder(atual);
                sb.replace(offset, offset + length, text);

                String numeros = sb.toString().replaceAll("[^0-9]", "");

                if (numeros.length() > 11) {
                    return;
                }

                StringBuilder formatado = new StringBuilder();

                for (int i = 0; i < numeros.length(); i++) {

                    if (i == 0) {
                        formatado.append("(");
                    }
                    if (i == 2) {
                        formatado.append(")");
                    }
                    if (i == 7) {
                        formatado.append("-");
                    }

                    formatado.append(numeros.charAt(i));

                }

                fb.replace(0, fb.getDocument().getLength(), formatado.toString(), attrs);
            }
        });

    }

    private boolean validarTelefone(String fone) {

        String numeros = fone.replaceAll("[^0-9]", "");

        if (numeros.length() != 11) {

            JOptionPane.showMessageDialog(null, "Telefone inválido!\nDigite 11 números.\nEX: (51) 98765-4321"
            );

            return false;
        }

        return true;
    }

    private void configurarMascaraData() {
        ((AbstractDocument) txtDataCad.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override
            public void replace(FilterBypass fb, int offset, int length,
                    String text, AttributeSet attrs)
                    throws BadLocationException {

                if (!text.matches("\\d*")) {
                    return;
                }
                String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder sb = new StringBuilder(atual);
                sb.replace(offset, offset + length, text);

                String numeros = sb.toString().replaceAll("[^0-9]", "");

                if (numeros.length() > 12) {
                    return;
                }

                StringBuilder formatado = new StringBuilder();

                for (int i = 0; i < numeros.length(); i++) {
                    formatado.append(numeros.charAt(i));

                    if (i == 1 || i == 3) {
                        formatado.append("/");
                    }
                    if (i == 7) {
                        formatado.append(" ");
                    }
                    if (i == 9) {
                        formatado.append(":");
                    }
                }

                fb.replace(0, fb.getDocument().getLength(), formatado.toString(), attrs);
            }
        });
    }

    private void configurarMascaraBuscaTelefone() {

        ((AbstractDocument) txtBuscarTelefone.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {

                if (!text.matches("\\d*")) {
                    return;
                }

                String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder sb = new StringBuilder(atual);
                sb.replace(offset, offset + length, text);

                String numeros = sb.toString().replaceAll("[^0-9]", "");

                if (numeros.length() > 11) {
                    return;
                }

                StringBuilder formatado = new StringBuilder();

                for (int i = 0; i < numeros.length(); i++) {

                    if (i == 0) {
                        formatado.append("(");
                    }
                    if (i == 2) {
                        formatado.append(")");
                    }
                    if (i == 7) {
                        formatado.append("-");
                    }

                    formatado.append(numeros.charAt(i));

                }

                fb.replace(0, fb.getDocument().getLength(), formatado.toString(), attrs);
            }
        });

    }

    private String escolherStatus() {
        String[] opcoes = {"Pendente", "Pago"};

        int escolha = JOptionPane.showOptionDialog(
                this,
                "Qual o status do pagamento?",
                "Status do Agendamento",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == 0) {
            return "pendente";
        }
        if (escolha == 1) {
            return "pago";
        }

        return "pendente";

    }

    private void configurarBotaoAdicionar(JButton btn) {
        btn.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btn.doClick(); //simula clique
                }

            }

        });

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dataHora = txtDataCad.getText().trim();

                // SE ESTIVER VAZIO, NÃO FAZ NADA E SAI DO MÉTODO
                if (dataHora.isEmpty()) {
                    return;

                }

                // SEGUE COM A VALIDAÇÃO
                if (!dataHora.matches("\\d{2}/\\d{2}/\\d{4}\\s\\d{2}:\\d{2}")) {
                    JOptionPane.showMessageDialog(null, "Data inválida!");
                    foco(txtDataCad);
                    return;
                }

                LocalDate data;
                LocalTime hora;

                try {

                    String[] p = dataHora.split(" ");

                    // Garante o parse estrito de datas (impede dias inválidos como 30/02)
                    DateTimeFormatter fData = DateTimeFormatter
                            .ofPattern("dd/MM/uuuu")
                            .withResolverStyle(java.time.format.ResolverStyle.STRICT);

                    DateTimeFormatter fHora
                            = DateTimeFormatter.ofPattern("HH:mm");

                    data = java.time.LocalDate.parse(p[0], fData);
                    hora = java.time.LocalTime.parse(p[1], fHora);

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Data ou hora inválida!\n\n"
                            + "Verifique:\n"
                            + "- Dia válido para o mês\n"
                            + "- Formato correto: 28/02/2026 14:30",
                            "Erro de Data",
                            JOptionPane.WARNING_MESSAGE
                    );

                    foco(txtDataCad);
                    txtDataCad.selectAll();

                    return;
                }

                String foneDigitado = txtFone.getText();
                String fone = foneDigitado.replaceAll("[^0-9]", "");
                String nomeServico = comboServicos.getSelectedItem().toString();

                Agendamento agendamentoEncontrado = null;

                AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

                List<Agendamento> agendamentosCliente
                        = agendamentoDAO.buscarAgendamentosPorTelefone(fone);

                for (Agendamento a : agendamentosCliente) {
                    if (a.getDataAgendamento() != null
                            && a.getHoraInicio() != null
                            && a.getDataAgendamento().equals(data)
                            && a.getHoraInicio().equals(hora)) {

                        agendamentoEncontrado = a;
                        break;
                    }
                }

                Servico s = criarServicoPorNome(nomeServico);

                if (s == null) {
                    JOptionPane.showMessageDialog(null, "Serviço inválido!");
                    return;
                }

                int duracaoNova = s.getDuracao_servico();

                if (agendamentoEncontrado != null) {
                    duracaoNova += agendamentoEncontrado.getDuracaoTotal();
                }

                if (existeConflito(data, hora, duracaoNova, s, fone, agendamentoAtual)) {
                    JOptionPane.showMessageDialog(null,
                            "Conflito de horário!\nEste serviço sobrepõe outro agendamento.");
                    foco(txtDataCad);
                    return;
                }

                String nome = txtNome.getText().trim();

                if (agendamentoEncontrado != null) {
                    agendamentoAtual = agendamentoEncontrado;
                } else {

                    ClienteDAO clienteDAO = new ClienteDAO();

                    Cliente cliente
                            = clienteDAO.buscarPorTelefone(fone);

                    if (cliente == null) {

                        cliente = clienteDAO.buscarPorEmail(txtEmail.getText().trim());

                        if (cliente != null) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Já existe um cliente cadastrado com este e-mail.\n"
                                    + "Verifique o telefone informado.");

                            return;
                        }

                    }
                    if (cliente != null) {

                    } else {

                        cliente = new Cliente();

                        cliente.setNome_cliente(txtNome.getText().trim());
                        cliente.setSobrenome_cliente(txtSobrenome.getText().trim());
                        cliente.setFone_cliente(fone);
                        cliente.setEmail_cliente(txtEmail.getText().trim());

                        clienteDAO.inserir(cliente);

                    }

                    agendamentoAtual = new Agendamento();

                    agendamentoAtual.setCliente(cliente);
                    agendamentoAtual.setNomeCliente(nome);
                    agendamentoAtual.setFoneCliente(fone);
                    agendamentoAtual.setDataAgendamento(data);
                    agendamentoAtual.setHoraInicio(hora);
                    agendamentoAtual.setStatusPagamento("pendente");

                    agendamentoAtual.adicionarServico(s, s.getProfissional());

                    agendamentoDAO.inserir(agendamentoAtual);

                }

                agendamentoDAO.atualizarValorTotal(agendamentoAtual);

                double totalCliente = 0;

                List<Agendamento> agendamentoCliente
                        = agendamentoDAO.buscarAgendamentosPorTelefone(fone);

                for (Agendamento a : agendamentoCliente) {
                    totalCliente += a.getValor_total();
                }

                txtValorTotal.setText(
                        String.format("R$ %.2f", totalCliente)
                );

                if ("pendente".equalsIgnoreCase(agendamentoAtual.getStatusPagamento())) {
                    String statusPagamento = escolherStatus();

                    if (statusPagamento != null && !statusPagamento.isEmpty()) {

                        agendamentoAtual.setStatusPagamento(statusPagamento);

                        agendamentoDAO.atualizarStatus(agendamentoAtual);

                    }

                }
                atualizarTabela();

                if ("pago".equalsIgnoreCase(agendamentoAtual.getStatusPagamento())) {

                    adicionarAoCaixa();
                }

                int resposta = JOptionPane.showConfirmDialog(
                        TelaAgendamento_Cadastro.this,
                        "Deseja adicionar mais um serviço para esta cliente",
                        "Adicionar Serviço",
                        JOptionPane.YES_NO_OPTION
                );

                if (resposta == JOptionPane.YES_OPTION) {

                    EventQueue.invokeLater(() -> {
                        txtDataCad.setText("");
                        comboServicos.setSelectedIndex(0);
                        txtDataCad.requestFocusInWindow();

                    });

                } else {

                    EventQueue.invokeLater(() -> {
                        agendamentoAtual = null;
                        limparCampos();
                        txtNome.requestFocusInWindow();

                    });

                }

            }
        });

    }

    private void adicionarAoCaixa() {

        AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

        List<Agendamento> lista = agendamentoDAO.listarTodos();

        CaixaDAO caixaDAO = new CaixaDAO();

        for (Agendamento ag : lista) {

            if ("pago".equalsIgnoreCase(ag.getStatusPagamento())) {

                for (ItemAgendamento item : ag.getItens()) {

                    Servico serv = item.getServico();

                    if (serv == null) {

                        continue;
                    }

                    double valor = serv.getValor_servico();

                    Integer idProfissional = null;

                    if (item.getProfissional() != null) {

                        idProfissional
                                = item.getProfissional().getId_profissional();

                    }

                    // Evita lançamentos duplicados no caixa para o mesmo agendamento
                    boolean jaExiste = caixaDAO.existeLancamento(
                            ag.getId_agendamento(),
                            serv.getNome_servico(),
                            valor,
                            idProfissional
                    );

                    if (!jaExiste) {

                        Caixa caixa = new Caixa();

                        caixa.setAgendamento(ag);
                        caixa.setProfissional(item.getProfissional());
                        caixa.setDescricao(serv.getNome_servico());
                        caixa.setTipo_caixa("entrada");
                        caixa.setValor_caixa(valor);

                        caixaDAO.inserir(caixa);

                    }

                }
            }

        }

    }

    private boolean existeConflito(LocalDate data, LocalTime hora,
            int duracaoNova, Servico novoServico, String foneCliente, Agendamento ignorar) {

        LocalTime fimNovo = hora.plusMinutes(duracaoNova);

        AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

        List<Agendamento> listaAgendamentos
                = agendamentoDAO.listarTodos();

        for (Agendamento a : listaAgendamentos) {

            if (a == ignorar) {
                continue;
            }

            if (!a.getDataAgendamento().equals(data)) {
                continue;
            }

            LocalTime inicioExistente = a.getHoraInicio();
            LocalTime fimExistente = inicioExistente.plusMinutes(a.getDuracaoTotal());

            // Verifica sobreposição de horários da cliente e da profissional
            boolean conflitoHorario
                    = hora.isBefore(fimExistente)
                    && fimNovo.isAfter(inicioExistente);

            if (a.getFoneCliente().equals(foneCliente) && conflitoHorario) {
                JOptionPane.showMessageDialog(null,
                        "Esta cliente já possui um serviço nesse horário.");
                return true;
            }

            for (ItemAgendamento item : a.getItens()) {

                Profissional profExistente = item.getProfissional();
                Profissional profNovo = novoServico.getProfissional();

                if (profExistente != null
                        && profNovo != null
                        && profExistente.getId_profissional()
                        == profNovo.getId_profissional()
                        && conflitoHorario) {

                    JOptionPane.showMessageDialog(null,
                            "A profissional " + profExistente.getNome_prof()
                            + " já possui atendimento nesse horário.");
                    return true;

                }
            }
        }
        return false;
    }

    private Profissional buscarProfissionalPorNome(String nomeCompleto) {

        ProfissionalDAO profissionalDAO = new ProfissionalDAO();

        List<Profissional> profissionais
                = profissionalDAO.listarTodos();

        for (Profissional p : profissionais) {

            String nome
                    = p.getNome_prof() + " " + p.getSobrenome_prof();

            if (nome.equalsIgnoreCase(nomeCompleto)) {
                return p;
            }
        }
        return null;
    }

    private Servico criarServicoPorNome(String nomeServico) {
        Servico s = new Servico();
        s.setNome_servico(nomeServico);

        switch (nomeServico) {

            case "Corte Clássico Feminino" -> {
                s.setId_servico(4);
                s.setNome_servico(nomeServico);
                s.setValor_servico(70.0);
                s.setDuracao_servico(60);
                s.setProfissional(buscarProfissionalPorNome(
                        "Mariana Costa"));
            }

            case "Corte Moderno Feminino" -> {
                s.setId_servico(5);
                s.setNome_servico(nomeServico);
                s.setValor_servico(90.0);
                s.setDuracao_servico(90);
                s.setProfissional(buscarProfissionalPorNome(
                        "Mariana Costa"));
            }

            case "Corte Afro" -> {
                s.setId_servico(9);
                s.setNome_servico(nomeServico);
                s.setValor_servico(110.0);
                s.setDuracao_servico(120);
                s.setProfissional(buscarProfissionalPorNome(
                        "Renata Souza"));
            }

            case "Hidratação Afro" -> {
                s.setId_servico(10);
                s.setNome_servico(nomeServico);
                s.setValor_servico(60.0);
                s.setDuracao_servico(45);
                s.setProfissional(buscarProfissionalPorNome(
                        "Renata Souza"));
            }

            case "Mechas" -> {
                s.setId_servico(7);
                s.setNome_servico(nomeServico);
                s.setValor_servico(80.0);
                s.setDuracao_servico(90);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));

            }

            case "Pintura Completa" -> {
                s.setId_servico(6);
                s.setNome_servico(nomeServico);
                s.setValor_servico(120.0);
                s.setDuracao_servico(120);
                s.setProfissional(buscarProfissionalPorNome(
                        "Mariana Costa"));
            }

            case "Relaxamento Capilar" -> {
                s.setId_servico(8);
                s.setNome_servico(nomeServico);
                s.setValor_servico(100.0);
                s.setDuracao_servico(90);
                s.setProfissional(buscarProfissionalPorNome(
                        "Paula Mendes"));
            }

            case "Manicure" -> {
                s.setId_servico(1);
                s.setNome_servico(nomeServico);
                s.setValor_servico(40.0);
                s.setDuracao_servico(40);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            case "Pedicure" -> {
                s.setId_servico(2);
                s.setNome_servico(nomeServico);
                s.setValor_servico(50.0);
                s.setDuracao_servico(50);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            case "Pé e Mão" -> {
                s.setId_servico(3);
                s.setNome_servico(nomeServico);
                s.setValor_servico(80.0);
                s.setDuracao_servico(50);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            case "Alongamento de Unhas" -> {
                s.setId_servico(12);
                s.setNome_servico(nomeServico);
                s.setValor_servico(120.0);
                s.setDuracao_servico(120);
                s.setProfissional(buscarProfissionalPorNome(
                        "Camila Dias"));
            }

            case "Limpeza Facial" -> {
                s.setId_servico(13);
                s.setNome_servico(nomeServico);
                s.setValor_servico(120.0);
                s.setDuracao_servico(90);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            case "Buço" -> {
                s.setId_servico(14);
                s.setNome_servico(nomeServico);
                s.setValor_servico(25.0);
                s.setDuracao_servico(20);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            case "Sobrancelha" -> {
                s.setId_servico(15);
                s.setNome_servico(nomeServico);
                s.setValor_servico(25.0);
                s.setDuracao_servico(20);
                s.setProfissional(buscarProfissionalPorNome(
                        "Lia Mengue"));
            }

            default -> {

                return null;
            }

        }
        return s;
    }

    private void atualizarTabela() {

        // Limpa a tabela
        modeloTabela.setRowCount(0);

        int idLinha = 1;

        AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

        List<Agendamento> lista
                = agendamentoDAO.listarTodos();

        for (Agendamento a : lista) {

            for (ItemAgendamento item : a.getItens()) {

                Servico s = item.getServico();

                modeloTabela.addRow(new Object[]{
                    idLinha++,
                    a.getNomeCliente(),
                    s.getNome_servico(),
                    item.getProfissional().getNome_prof(),
                    a.getDataAgendamento(),
                    a.getHoraInicio(),
                    String.format("R$ %.2f", s.getValor_servico()),
                    a.getStatusPagamento()

                });
            }
        }

    }

    private void criarTabela() {

        modeloTabela = new DefaultTableModel(
                new String[]{
                    "ID",
                    "Cliente",
                    "Serviço",
                    "Profissional",
                    "Data",
                    "Hora",
                    "Valor (R$)",
                    "Status"

                }, 0
        );

        tabelaAgendamentos = new JTable(modeloTabela);

        tabelaAgendamentos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabelaAgendamentos.setForeground(CoresProjeto.BORDO);
        tabelaAgendamentos.setBackground(CoresProjeto.CINZA);

        tabelaAgendamentos.setGridColor(CoresProjeto.BORDO);
        tabelaAgendamentos.setShowGrid(true);

        tabelaAgendamentos.setRowHeight(28);

        tabelaAgendamentos.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        tabelaAgendamentos.getTableHeader().setForeground(
                CoresProjeto.BORDO
        );

        tabelaAgendamentos.getTableHeader().setBackground(
                CoresProjeto.ROSA_SUAVE
        );

        tabelaAgendamentos.getTableHeader().setBorder(
                BorderFactory.createLineBorder(CoresProjeto.BORDO, 1)
        );

        tabelaAgendamentos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        centralizado.setForeground(CoresProjeto.BORDO);
        centralizado.setBackground(CoresProjeto.CINZA);
        centralizado.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        DefaultTableCellRenderer cabecalhoCentralizado
                = (DefaultTableCellRenderer) tabelaAgendamentos.getTableHeader().getDefaultRenderer();
        cabecalhoCentralizado.setHorizontalAlignment(SwingConstants.CENTER);

        DefaultTableCellRenderer alinhadoEsquerda = new DefaultTableCellRenderer();
        alinhadoEsquerda.setHorizontalAlignment(SwingConstants.LEFT);
        alinhadoEsquerda.setForeground(CoresProjeto.BORDO);
        alinhadoEsquerda.setBackground(CoresProjeto.CINZA);
        alinhadoEsquerda.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        tabelaAgendamentos.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        tabelaAgendamentos.getColumnModel().getColumn(0).setPreferredWidth(45);  // ID
        tabelaAgendamentos.getColumnModel().getColumn(1).setPreferredWidth(120); // Cliente
        tabelaAgendamentos.getColumnModel().getColumn(2).setPreferredWidth(160); // Serviço
        tabelaAgendamentos.getColumnModel().getColumn(3).setPreferredWidth(110); // Profissional
        tabelaAgendamentos.getColumnModel().getColumn(4).setPreferredWidth(100); // Data
        tabelaAgendamentos.getColumnModel().getColumn(5).setPreferredWidth(65);  // Hora
        tabelaAgendamentos.getColumnModel().getColumn(6).setPreferredWidth(85);  // Valor (R$)
        tabelaAgendamentos.getColumnModel().getColumn(7).setPreferredWidth(98);  // Status

        tabelaAgendamentos.getColumnModel().getColumn(0).setCellRenderer(centralizado); // ID
        tabelaAgendamentos.getColumnModel().getColumn(1).setCellRenderer(centralizado); // Cliente
        tabelaAgendamentos.getColumnModel().getColumn(2).setCellRenderer(centralizado); // Serviço
        tabelaAgendamentos.getColumnModel().getColumn(3).setCellRenderer(centralizado); // Profissional
        tabelaAgendamentos.getColumnModel().getColumn(4).setCellRenderer(centralizado); // Data
        tabelaAgendamentos.getColumnModel().getColumn(5).setCellRenderer(centralizado); // Hora
        tabelaAgendamentos.getColumnModel().getColumn(6).setCellRenderer(centralizado); // Valor

        CoresProjeto.aplicarGradeTabela(tabelaAgendamentos);
        tabelaAgendamentos.getColumnModel().getColumn(7)
                .setCellRenderer(CoresProjeto.criarRendererStatus()); // Status

        scrollTabela = new JScrollPane(tabelaAgendamentos);
        scrollTabela.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));

        scrollTabela.setBounds(32, 480, 783, 195);
        painelCorpo.add(scrollTabela);

    }

    private void posicionarFormulario() {
        int larguraPainel = painelCorpo.getWidth();
        int alturaPainel = painelCorpo.getHeight();

        if (larguraPainel <= 0) {
            larguraPainel = 844;
        }
        if (alturaPainel <= 0) {
            alturaPainel = 655;
        }

        double fatorBruto = ResponsividadeLayout.calcularFatorEscala(painelCorpo, 844, 655);
        double fator = Math.min(fatorBruto, 1.25);

        // Progresso de 0.0 (janela menor) até 1.0 (janela ampla/maximizada)
        double progressoLargura = Math.min(1.0, Math.max(0.0, (larguraPainel - 844.0) / (1695.0 - 844.0)));

        int margemExterna = (int) Math.round(20 + (18 * progressoLargura));

        // Em janela menor abre moderadamente; ao maximizar abre bem mais o centro
        int espacoColunasMin = 90;
        int espacoColunasMax = 320;
        int espacoColunas = (int) Math.round(espacoColunasMin + ((espacoColunasMax - espacoColunasMin) * progressoLargura));
        espacoColunas = Math.min(espacoColunas, Math.max(50, (larguraPainel - (margemExterna * 2)) - 440));

        int larguraDisponivel = Math.max(520, larguraPainel - (margemExterna * 2));

        // Em janela menor aproxima mais as pontas dos campos da largura da tabela
        int larguraCampoMin = 335;
        int larguraCampoMax = 610;
        int larguraCampoAlvo = (int) Math.round(larguraCampoMin + ((larguraCampoMax - larguraCampoMin) * progressoLargura));
        int larguraCampo = Math.min(larguraCampoAlvo, Math.max(220, (larguraDisponivel - espacoColunas) / 2));

        // Fator focado na altura com ganho extra suave quando a tela maximiza
        double fatorAlturaBruto = (double) alturaPainel / 618.0;
        double fatorAltura = Math.min(1.30, Math.max(0.94, fatorAlturaBruto));
        double fatorVerticalSuave = 1.0 + ((fatorAltura - 1.0) * 0.85);

        // Campos um pouco mais encorpados com o ganho vertical, mantendo piso na tela pequena
        int alturaCampo = Math.min(50, Math.max(28, ResponsividadeLayout.escalar(36, fatorVerticalSuave)));
        int alturaRotulo = Math.max(20, ResponsividadeLayout.escalar(22, fatorVerticalSuave));

        int larguraBloco = (larguraCampo * 2) + espacoColunas;
        int offsetX = Math.max(20, (larguraPainel - larguraBloco) / 2);

        int xEsq = offsetX;
        int xDir = offsetX + larguraCampo + espacoColunas;

        // Mais respiro para o título e entre as linhas do formulário quando há altura
        int yBase = Math.max(84, ResponsividadeLayout.escalar(106, fatorVerticalSuave));
        int gapY = Math.max(56, ResponsividadeLayout.escalar(68, fatorVerticalSuave));

        lblNome.setBounds(xEsq, yBase, larguraCampo, alturaRotulo);
        txtNome.setBounds(xEsq, yBase + alturaRotulo, larguraCampo, alturaCampo);

        lblSobrenome.setBounds(xDir, yBase, larguraCampo, alturaRotulo);
        txtSobrenome.setBounds(xDir, yBase + alturaRotulo, larguraCampo, alturaCampo);

        int y2 = yBase + gapY;
        lblFone.setBounds(xEsq, y2, larguraCampo, alturaRotulo);
        txtFone.setBounds(xEsq, y2 + alturaRotulo, larguraCampo, alturaCampo);

        lblEmail.setBounds(xDir, y2, larguraCampo, alturaRotulo);
        txtEmail.setBounds(xDir, y2 + alturaRotulo, larguraCampo, alturaCampo);

        int y3 = y2 + gapY;
        lblDataCad.setBounds(xEsq, y3, larguraCampo, alturaRotulo);
        txtDataCad.setBounds(xEsq, y3 + alturaRotulo, larguraCampo, alturaCampo);

        lblServicos.setBounds(xDir, y3, larguraCampo, alturaRotulo);
        comboServicos.setBounds(xDir, y3 + alturaRotulo, larguraCampo, alturaCampo);

        int larguraBotao = Math.min(240, Math.max(165, ResponsividadeLayout.escalar(195, fator)));
        int alturaBotao = Math.max(28, ResponsividadeLayout.escalar(35, fatorVerticalSuave));
        int xBotao = xDir + Math.max(10, (larguraCampo - larguraBotao) / 2);
        int yBotao = y3 + alturaRotulo + alturaCampo + Math.max(9, ResponsividadeLayout.escalar(13, fatorVerticalSuave));
        btnAdicionar.setBounds(xBotao, yBotao, larguraBotao, alturaBotao);

        int yBusca = Math.max(
                y3 + gapY + Math.max(60, ResponsividadeLayout.escalar(72, fatorVerticalSuave)),
                yBotao + alturaBotao + Math.max(10, ResponsividadeLayout.escalar(14, fatorVerticalSuave))
        );

        lblBuscarTelefone.setBounds(xEsq, yBusca, larguraCampo, alturaRotulo);
        txtBuscarTelefone.setBounds(xEsq, yBusca + alturaRotulo, larguraCampo, alturaCampo);

        lblValorTotal.setBounds(xDir, yBusca, larguraCampo, alturaRotulo);
        txtValorTotal.setBounds(xDir, yBusca + alturaRotulo, larguraCampo, alturaCampo);

        int larguraCheck = Math.max(135, ResponsividadeLayout.escalar(160, fator));
        int alturaCheck = Math.max(22, ResponsividadeLayout.escalar(27, fatorVerticalSuave));
        int xCheck = offsetX + (larguraBloco - larguraCheck) / 2;
        int yCheck = yBusca + alturaRotulo + alturaCampo + Math.max(11, ResponsividadeLayout.escalar(16, fatorVerticalSuave));
        chkFidelidade.setBounds(xCheck, yCheck, larguraCheck, alturaCheck);
    }

    private void posicionarTabelaResponsiva() {
        if (scrollTabela == null || painelCorpo == null) {
            return;
        }

        int larguraPainel = painelCorpo.getWidth();
        int alturaPainel = painelCorpo.getHeight();

        if (larguraPainel <= 0) {
            larguraPainel = 844;
        }
        if (alturaPainel <= 0) {
            alturaPainel = 655;
        }

        double fator = Math.min(ResponsividadeLayout.calcularFatorEscala(painelCorpo, 844, 655), 1.25);

        int baseChk = (chkFidelidade != null && chkFidelidade.getHeight() > 0)
                ? chkFidelidade.getY() + chkFidelidade.getHeight()
                : ResponsividadeLayout.escalar(440, fator);

        int espacoAposChk = alturaPainel < 660
                ? 8
                : Math.max(16, ResponsividadeLayout.escalar(22, fator));

        int margemInferior = alturaPainel < 660
                ? 6
                : Math.max(14, ResponsividadeLayout.escalar(20, fator));

        int margemLateral = larguraPainel < 860
                ? 16
                : Math.max(24, ResponsividadeLayout.escalar(36, fator));

        int alturaLinha = alturaPainel < 680
                ? Math.max(26, ResponsividadeLayout.escalar(30, fator))
                : Math.min(46, Math.max(36, ResponsividadeLayout.escalar(40, fator)));

        int alturaCabecalho = alturaPainel < 680
                ? Math.max(26, ResponsividadeLayout.escalar(30, fator))
                : Math.min(44, Math.max(34, ResponsividadeLayout.escalar(38, fator)));

        int yTabela = baseChk + espacoAposChk;
        int xTabela = margemLateral;
        int larguraTabela = Math.max(260, larguraPainel - (margemLateral * 2));

        // Cabeçalho + 6 linhas com pequena folga para bordas do JScrollPane
        int alturaAlvoSeisLinhas = alturaCabecalho + (alturaLinha * 6) + 8;
        int alturaMinimaTabela = alturaPainel < 640 ? 105 : 130;
        int alturaDisponivelTabela = Math.max(alturaMinimaTabela, alturaPainel - yTabela - margemInferior);
        int alturaTabela = Math.min(alturaAlvoSeisLinhas, alturaDisponivelTabela);

        scrollTabela.setBounds(xTabela, yTabela, larguraTabela, alturaTabela);

        if (tabelaAgendamentos != null) {
            tabelaAgendamentos.setRowHeight(alturaLinha);
            if (tabelaAgendamentos.getTableHeader() != null) {
                java.awt.Dimension dimCabecalho = tabelaAgendamentos.getTableHeader().getPreferredSize();
                tabelaAgendamentos.getTableHeader().setPreferredSize(
                        new java.awt.Dimension(dimCabecalho.width, alturaCabecalho)
                );
            }
        }
    }

    private void foco(JComponent c) {
        EventQueue.invokeLater(() -> {
            c.requestFocusInWindow();
            if (c instanceof JTextField) {
                ((JTextField) c).selectAll();
            }
        });
    }

    private void limparCampos() {

        txtNome.setText("");
        txtSobrenome.setText("");
        txtFone.setText("");
        txtEmail.setText("");
        txtDataCad.setText("");
        txtBuscarTelefone.setText("");
        txtValorTotal.setText("");

        comboServicos.setSelectedIndex(0);
        chkFidelidade.setSelected(false);

        cadastroCompleto = false;
        buscaPorEmail = false;

        agendamentoAtual = null;

    }

}
