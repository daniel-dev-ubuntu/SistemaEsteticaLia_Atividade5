package br.com.esteticalia.view;

import br.com.esteticalia.util.CoresProjeto;
import br.com.esteticalia.util.ResponsividadeLayout;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MenuLateral extends JPanel {

    private JPanel painelConteudo;
    private JPanel painelRodape;
    private JLabel titulo;
    private JLabel lblAgendamento;
    private JLabel lblProfissionais;
    private JLabel lblCaixa;
    private JButton btnNovoProfissional;
    private JButton btnEditarComissao;
    private JButton btnAlterarStatus;
    private JButton btnSairSistema;
    private String usuario;

    private Font fonteTituloBase;
    private Font fonteLabelAtivoBase;
    private Font fonteLabelInativoBase;
    private Font fonteBotaoBase;

    private final Color COR_TEXTO_ATIVO = new Color(211, 47, 47);
    private final Color COR_TEXTO_INATIVO = CoresProjeto.BORDO;

    public MenuLateral(JFrame telaAtual, String usuario) {
        this(telaAtual, usuario, "Agendamentos");
    }

    public MenuLateral(JFrame telaAtual, String usuario, String telaAtiva) {
        this.usuario = usuario;
        boolean ehAdministradora = usuario != null && usuario.equalsIgnoreCase("Lia");

        setLayout(new BorderLayout());
        setBackground(CoresProjeto.ROSA_SUAVE);
        setPreferredSize(new Dimension(180, 768));
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, CoresProjeto.ROSA));

        painelConteudo = new JPanel(null);
        painelConteudo.setOpaque(false);
        add(painelConteudo, BorderLayout.CENTER);

        painelRodape = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelRodape.setOpaque(false);

        btnSairSistema = new JButton("Sair do Sistema");
        btnSairSistema.setPreferredSize(new Dimension(160, 32));
        estilizarBotao(btnSairSistema);
        painelRodape.add(btnSairSistema);
        add(painelRodape, BorderLayout.SOUTH);

        titulo = new JLabel("ESTÉTICA LIA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(CoresProjeto.BORDO);
        painelConteudo.add(titulo);

        boolean isAgendamentosAtivo = telaAtiva.equalsIgnoreCase("Agendamentos");
        boolean isProfissionaisAtivo = telaAtiva.equalsIgnoreCase("Profissionais");
        boolean isCaixaAtivo = telaAtiva.equalsIgnoreCase("Caixa");

        lblAgendamento = criarLabelClicavel("\u25A3  Agendamentos", isAgendamentosAtivo);
        lblProfissionais = criarLabelClicavel("\u2702  Profissionais", isProfissionaisAtivo);
        lblProfissionais.setVisible(ehAdministradora);

        lblCaixa = criarLabelClicavel("\uFF04  Caixa", isCaixaAtivo);
        lblCaixa.setVisible(ehAdministradora);

        painelConteudo.add(lblAgendamento);
        painelConteudo.add(lblProfissionais);
        painelConteudo.add(lblCaixa);

        btnAlterarStatus = new JButton("\u21BB  Alterar Status");
        estilizarBotao(btnAlterarStatus);
        painelConteudo.add(btnAlterarStatus);

        btnNovoProfissional = new JButton("\u2795  Novo Profissional");
        estilizarBotao(btnNovoProfissional);
        painelConteudo.add(btnNovoProfissional);

        btnEditarComissao = new JButton("\u270F  Editar Comissão");
        estilizarBotao(btnEditarComissao);
        painelConteudo.add(btnEditarComissao);

        fonteTituloBase = titulo.getFont();
        fonteLabelAtivoBase = new Font("Segoe UI", Font.BOLD | Font.ITALIC, 15);
        fonteLabelInativoBase = new Font("Segoe UI", Font.PLAIN | Font.ITALIC, 15);
        fonteBotaoBase = btnAlterarStatus.getFont();

        aplicarEscala(1.0);

        btnSairSistema.addActionListener(e -> {
            int opcao = JOptionPane.showConfirmDialog(
                    telaAtual,
                    "Deseja realmente sair e voltar para a tela de login?",
                    "Sair do Sistema",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {
                TelaLogin telaLogin = new TelaLogin();
                telaLogin.setVisible(true);
                if (telaAtual != null) {
                    telaAtual.dispose();
                }
            }
        });

        lblAgendamento.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!isAgendamentosAtivo) {
                    TelaAgendamento_Cadastro tela = new TelaAgendamento_Cadastro(usuario);
                    tela.setVisible(true);
                    telaAtual.dispose();
                }
            }
        });

        lblProfissionais.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!isProfissionaisAtivo) {
                    TelaProfissionais tela = new TelaProfissionais(usuario);
                    tela.setVisible(true);
                    telaAtual.dispose();
                }
            }
        });

        lblCaixa.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!isCaixaAtivo) {
                    TelaCaixa tela = new TelaCaixa(usuario);
                    tela.setVisible(true);
                    telaAtual.dispose();
                }
            }
        });
    }

    public void aplicarEscala(double fator) {
        double f = Math.min(Math.max(fator, 0.90), 1.25);

        int larguraMenu = Math.min(250, Math.max(175, ResponsividadeLayout.escalar(180, f)));
        int alturaAtual = getHeight() > 0 ? getHeight() : 768;
        setPreferredSize(new Dimension(larguraMenu, alturaAtual));

        int margemX = Math.max(12, ResponsividadeLayout.escalar(16, f));
        int larguraUtil = Math.max(140, larguraMenu - (margemX * 2));

        ResponsividadeLayout.aplicarFonteEscalada(titulo, fonteTituloBase, f, 15f);
        int yTitulo = Math.max(18, ResponsividadeLayout.escalar(22, f));
        int altTitulo = Math.max(28, ResponsividadeLayout.escalar(32, f));
        titulo.setBounds(margemX, yTitulo, larguraUtil, altTitulo);

        int yNav = yTitulo + altTitulo + Math.max(12, ResponsividadeLayout.escalar(14, f));
        int passoNav = Math.max(36, ResponsividadeLayout.escalar(40, f));
        int altNav = Math.max(28, ResponsividadeLayout.escalar(30, f));

        atualizarLabelNavegacao(lblAgendamento, margemX, yNav, larguraUtil, altNav, f);
        atualizarLabelNavegacao(lblProfissionais, margemX, yNav + passoNav, larguraUtil, altNav, f);
        atualizarLabelNavegacao(lblCaixa, margemX, yNav + (passoNav * 2), larguraUtil, altNav, f);

        int yAcoes = yNav + (passoNav * 3) + Math.max(20, ResponsividadeLayout.escalar(26, f));
        int passoBotao = Math.max(38, ResponsividadeLayout.escalar(42, f));
        int altBotao = Math.max(30, ResponsividadeLayout.escalar(32, f));

        atualizarBotaoAcao(btnAlterarStatus, margemX, yAcoes, larguraUtil, altBotao, f);
        atualizarBotaoAcao(btnNovoProfissional, margemX, yAcoes + passoBotao, larguraUtil, altBotao, f);
        atualizarBotaoAcao(btnEditarComissao, margemX, yAcoes + (passoBotao * 2), larguraUtil, altBotao, f);

        int larguraSair = Math.max(140, Math.min(larguraUtil, ResponsividadeLayout.escalar(160, f)));
        int alturaSair = Math.max(30, ResponsividadeLayout.escalar(34, f));
        btnSairSistema.setPreferredSize(new Dimension(larguraSair, alturaSair));
        ResponsividadeLayout.aplicarFonteEscalada(btnSairSistema, fonteBotaoBase, f, 12f);

        if (painelRodape != null) {
            painelRodape.setLayout(new FlowLayout(FlowLayout.CENTER, 10, Math.max(10, ResponsividadeLayout.escalar(14, f))));
            painelRodape.revalidate();
        }

        revalidate();
        repaint();
    }

    private void atualizarLabelNavegacao(JLabel lbl, int x, int y, int largura, int altura, double f) {
        if (lbl == null) {
            return;
        }
        boolean ativo = Boolean.TRUE.equals(lbl.getClientProperty("ativo"));
        Font base = ativo ? fonteLabelAtivoBase : fonteLabelInativoBase;
        ResponsividadeLayout.aplicarFonteEscalada(lbl, base, f, 14f);
        lbl.setBounds(x, y, largura, altura);
    }

    private void atualizarBotaoAcao(JButton btn, int x, int y, int largura, int altura, double f) {
        if (btn == null) {
            return;
        }
        ResponsividadeLayout.aplicarFonteEscalada(btn, fonteBotaoBase, f, 12f);
        btn.setBounds(x, y, largura, altura);
    }

    private JLabel criarLabelClicavel(String texto, boolean isAtivo) {
        JLabel lbl = new JLabel(texto);
        lbl.putClientProperty("ativo", isAtivo);

        if (isAtivo) {
            lbl.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 15));
            lbl.setForeground(COR_TEXTO_ATIVO);
        } else {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN | Font.ITALIC, 15));
            lbl.setForeground(COR_TEXTO_INATIVO);
        }

        lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lbl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isAtivo) {
                    lbl.setForeground(COR_TEXTO_ATIVO);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isAtivo) {
                    lbl.setForeground(COR_TEXTO_INATIVO);
                }
            }
        });

        return lbl;
    }

    public JButton getBtnNovoProfissional() {
        return btnNovoProfissional;
    }

    public JButton getBtnEditarComissao() {
        return btnEditarComissao;
    }

    public JButton getBtnAlterarStatus() {
        return btnAlterarStatus;
    }

    public void setAcaoNovoProfissional(ActionListener acao) {
        btnNovoProfissional.addActionListener(acao);
    }

    public void mostrarNovoProfissional(boolean mostrar) {
        btnNovoProfissional.setVisible(mostrar);
    }

    public void mostrarEditarComissao(boolean mostrar) {
        btnEditarComissao.setVisible(mostrar);
    }

    public void mostrarAlterarStatus(boolean mostrar) {
        btnAlterarStatus.setVisible(mostrar);
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(CoresProjeto.ROSA);
        botao.setForeground(CoresProjeto.BORDO);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 12));
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(CoresProjeto.BORDO, 1));
    }
}