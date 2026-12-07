package br.com.esteticalia.view;

import br.com.esteticalia.util.CoresProjeto;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MenuLateral extends JPanel {

    private JButton btnNovoProfissional;
    private JButton btnEditarComissao;
    private JButton btnAlterarStatus;
    private String usuario;

    // Cores para o Menu
    private final Color COR_TEXTO_ATIVO = new Color(211, 47, 47); // Vermelho/Rosa em destaque (#D32F2F)
    private final Color COR_TEXTO_INATIVO = CoresProjeto.BORDO;

    // --- CONSTRUTOR 1: Antigo (para manter compatibilidade se chamado sem o 3º parâmetro) ---
    public MenuLateral(JFrame telaAtual, String usuario) {
        this(telaAtual, usuario, "Agendamentos");
    }

    // --- CONSTRUTOR 2: Novo (recebe a tela ativa dinamicamente) ---
    public MenuLateral(JFrame telaAtual, String usuario, String telaAtiva) {

        this.usuario = usuario;
        boolean ehAdministradora = usuario.equalsIgnoreCase("Lia");

        setLayout(null);
        setBackground(CoresProjeto.ROSA_SUAVE);
        setBounds(0, 0, 180, 768);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, CoresProjeto.ROSA));

        // Título ESTÉTICA LIA
        JLabel titulo = new JLabel("ESTÉTICA LIA");
        titulo.setBounds(20, 20, 160, 30);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(CoresProjeto.BORDO);
        add(titulo);

        // --- VERIFICAÇÃO DE QUAL TELA ESTÁ ATIVA ---
        boolean isAgendamentosAtivo = telaAtiva.equalsIgnoreCase("Agendamentos");
        boolean isProfissionaisAtivo = telaAtiva.equalsIgnoreCase("Profissionais");
        boolean isCaixaAtivo = telaAtiva.equalsIgnoreCase("Caixa");

        // --- TÍTULOS CLICÁVEIS (COM SÍMBOLOS SEGUROS) ---
        JLabel lblAgendamento = criarLabelClicavel("\u25A3  Agendamentos", 20, 55, isAgendamentosAtivo);
        JLabel lblProfissionais = criarLabelClicavel("\u2702  Profissionais", 20, 95, isProfissionaisAtivo);
        lblProfissionais.setVisible(ehAdministradora);

        JLabel lblCaixa = criarLabelClicavel("\uFF04  Caixa", 20, 135, isCaixaAtivo);
        lblCaixa.setVisible(ehAdministradora);

        add(lblAgendamento);
        add(lblProfissionais);
        add(lblCaixa);

        // --- BOTÕES DE AÇÃO ---
        btnAlterarStatus = new JButton("\u21BB  Alterar Status");
        btnAlterarStatus.setBounds(10, 200, 160, 30);
        estilizarBotao(btnAlterarStatus);
        add(btnAlterarStatus);

        btnNovoProfissional = new JButton("\u2795  Novo Profissional");
        btnNovoProfissional.setBounds(10, 240, 160, 30);
        estilizarBotao(btnNovoProfissional);
        add(btnNovoProfissional);

        btnEditarComissao = new JButton("\u270F  Editar Comissão");
        btnEditarComissao.setBounds(10, 280, 160, 30);
        estilizarBotao(btnEditarComissao);
        add(btnEditarComissao);
        
        // --- BOTÃO SAIR DO SISTEMA (RETORNO AO LOGIN) ---
        JButton btnSairSistema = new JButton("Sair do Sistema");
        btnSairSistema.setBounds(10, 690, 160, 32);
        estilizarBotao(btnSairSistema);
        add(btnSairSistema);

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

        // --- EVENTOS DE CLIQUE (NAVEGAÇÃO) ---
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

    // Método fábrica para criar os rótulos interativos
    private JLabel criarLabelClicavel(String texto, int x, int y, boolean isAtivo) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(x, y, 150, 30);

        if (isAtivo) {
            lbl.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 15));
            lbl.setForeground(COR_TEXTO_ATIVO);
        } else {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN | Font.ITALIC, 15));
            lbl.setForeground(COR_TEXTO_INATIVO);
        }

        lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efeito Hover (mudar de cor ao passar o mouse apenas se não for a tela ativa)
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

    // GETTERS E MÉTODOS DE CONTROLE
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
