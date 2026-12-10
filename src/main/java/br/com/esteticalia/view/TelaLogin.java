package br.com.esteticalia.view;

import br.com.esteticalia.util.CoresProjeto;
import br.com.esteticalia.util.ResponsividadeLayout;
import java.awt.Dimension;
import javax.swing.JOptionPane;

public class TelaLogin extends javax.swing.JFrame {

    private java.awt.Font fonteTituloBase;
    private java.awt.Font fonteLabelBase;
    private java.awt.Font fonteCampoBase;
    private java.awt.Font fonteBotaoBase;

    public TelaLogin() {
        initComponents();

        fonteTituloBase = Lab_TituloLogin.getFont();
        fonteLabelBase = Lab_UsuarioLogin.getFont();
        fonteCampoBase = txt_LoginUsuario.getFont();
        fonteBotaoBase = btn_LoginUsuario.getFont();

        ResponsividadeLayout.configurarJanelaMaximizada(
                this,
                "Estética Lia - Login",
                1024,
                768,
                javax.swing.JFrame.EXIT_ON_CLOSE
        );

        pain_CabecalhoLogin.setMinimumSize(new Dimension(0, 45));
        pain_CabecalhoLogin.setPreferredSize(new Dimension(0, 45));

        pain_CentralLogin.setVisible(false);

        linhaRosa1.setBackground(CoresProjeto.ROSA);
        linhaRosa1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        linhaRosa1.setPreferredSize(new Dimension(800, 1));
        linhaRosa1.setMinimumSize(new Dimension(50, 1));

        linhaRosa2.setBackground(CoresProjeto.ROSA);
        linhaRosa2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        linhaRosa2.setPreferredSize(new Dimension(800, 1));
        linhaRosa2.setMinimumSize(new Dimension(50, 1));

        getContentPane().removeAll();
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(pain_CabecalhoLogin, java.awt.BorderLayout.NORTH);

        pain_CorpoLogin.setMinimumSize(new Dimension(0, 0));
        pain_CorpoLogin.setPreferredSize(new Dimension(1024, 723));
        pain_CorpoLogin.setLayout(new java.awt.GridBagLayout());
        getContentPane().add(pain_CorpoLogin, java.awt.BorderLayout.CENTER);

        centralizarFormularioLogin();

        txt_LoginUsuario.setBackground(CoresProjeto.ROSA_SUAVE);
        txt_SenhaUsuario.setBackground(CoresProjeto.ROSA_SUAVE);

        txt_LoginUsuario.setBorder(javax.swing.BorderFactory.createLineBorder(CoresProjeto.ROSA, 1, true));
        txt_SenhaUsuario.setBorder(javax.swing.BorderFactory.createLineBorder(CoresProjeto.ROSA, 1, true));

        txt_LoginUsuario.setForeground(new java.awt.Color(102, 50, 50));
        txt_SenhaUsuario.setForeground(new java.awt.Color(102, 50, 50));

        txt_LoginUsuario.setCaretColor(new java.awt.Color(102, 50, 50));
        txt_SenhaUsuario.setCaretColor(new java.awt.Color(102, 50, 50));

        Lab_UsuarioLogin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Lab_SenhaUsuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Lab_TituloLogin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        txt_LoginUsuario.requestFocusInWindow();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                txt_LoginUsuario.setText("");
                txt_SenhaUsuario.setText("");
                txt_LoginUsuario.requestFocusInWindow();
            }
        });

        // --- NAVEGAÇÃO E VALIDAÇÃO: CAMPO DE USUÁRIO ---
        // Seta para baixo: Pula direto para o campo de Senha
        // Enter: Valida o campo (não aceita vazio/inválido) e transfere o foco se correto
        txt_LoginUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {

                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_DOWN) {
                    txt_SenhaUsuario.requestFocus();
                }

                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    String textoUsuario = txt_LoginUsuario.getText().trim();

                    if (textoUsuario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "O campo Usuário não pode estar vazio!");
                        txt_LoginUsuario.requestFocusInWindow();

                    } else if (textoUsuario.equalsIgnoreCase("Lia")
                            || textoUsuario.equalsIgnoreCase("Funcionario")) {

                        txt_SenhaUsuario.requestFocus();

                    } else {

                        JOptionPane.showMessageDialog(null, "Usuário não reconhecido!");
                        java.awt.EventQueue.invokeLater(() -> {
                            txt_LoginUsuario.requestFocusInWindow();
                            txt_LoginUsuario.selectAll();
                        });

                    }
                }
            }
        });

        btn_LoginUsuario.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                efetuarLogin();
            }
        });

        // --- NAVEGAÇÃO: CAMPO DE SENHA ---
        // Seta para cima: Retorna ao campo de Usuário
        // Enter: Dispara a tentativa de login
        txt_SenhaUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    efetuarLogin();
                }
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_UP) {
                    txt_LoginUsuario.requestFocus();
                }
            }
        });

        ResponsividadeLayout.aoRedimensionar(pain_CorpoLogin, this::escalarTelaLogin);
        ResponsividadeLayout.exibirMaximizada(this);
        escalarTelaLogin();
    }

    private void centralizarFormularioLogin() {
        pain_CorpoLogin.removeAll();

        pain_CentralLogin.setVisible(true);
        pain_CentralLogin.setMinimumSize(new Dimension(0, 24));
        pain_CentralLogin.setPreferredSize(new Dimension(800, 24));
        pain_CentralLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));

        linhaRosa1.setMinimumSize(new Dimension(0, 1));
        linhaRosa1.setPreferredSize(new Dimension(800, 1));
        linhaRosa1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        linhaRosa2.setMinimumSize(new Dimension(0, 1));
        linhaRosa2.setPreferredSize(new Dimension(800, 1));
        linhaRosa2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        java.awt.GridBagConstraints restricoes = new java.awt.GridBagConstraints();
        restricoes.gridx = 0;
        restricoes.weightx = 1.0;
        restricoes.anchor = java.awt.GridBagConstraints.CENTER;

        restricoes.gridy = 0;
        restricoes.fill = java.awt.GridBagConstraints.NONE;
        restricoes.insets = new java.awt.Insets(6, 20, 10, 20);
        pain_CorpoLogin.add(Lab_TituloLogin, restricoes);

        restricoes.gridy = 1;
        restricoes.fill = java.awt.GridBagConstraints.HORIZONTAL;
        restricoes.insets = new java.awt.Insets(0, 0, 6, 0);
        pain_CorpoLogin.add(linhaRosa1, restricoes);

        restricoes.gridy = 2;
        restricoes.fill = java.awt.GridBagConstraints.HORIZONTAL;
        restricoes.insets = new java.awt.Insets(0, 0, 6, 0);
        pain_CorpoLogin.add(pain_CentralLogin, restricoes);

        restricoes.gridy = 3;
        restricoes.fill = java.awt.GridBagConstraints.HORIZONTAL;
        restricoes.insets = new java.awt.Insets(0, 0, 16, 0);
        pain_CorpoLogin.add(linhaRosa2, restricoes);

        restricoes.gridy = 4;
        restricoes.fill = java.awt.GridBagConstraints.NONE;
        restricoes.insets = new java.awt.Insets(8, 20, 6, 20);
        pain_CorpoLogin.add(Lab_UsuarioLogin, restricoes);

        restricoes.gridy = 5;
        restricoes.insets = new java.awt.Insets(0, 20, 22, 20);
        pain_CorpoLogin.add(txt_LoginUsuario, restricoes);

        restricoes.gridy = 6;
        restricoes.insets = new java.awt.Insets(4, 20, 6, 20);
        pain_CorpoLogin.add(Lab_SenhaUsuario, restricoes);

        restricoes.gridy = 7;
        restricoes.insets = new java.awt.Insets(0, 20, 28, 20);
        pain_CorpoLogin.add(txt_SenhaUsuario, restricoes);

        restricoes.gridy = 8;
        restricoes.insets = new java.awt.Insets(4, 20, 14, 20);
        pain_CorpoLogin.add(btn_LoginUsuario, restricoes);
    }

    private void escalarTelaLogin() {
        double fator = ResponsividadeLayout.calcularFatorEscala(pain_CorpoLogin, 1024, 723);

        ResponsividadeLayout.aplicarFonteEscalada(Lab_TituloLogin, fonteTituloBase, fator, 28f);
        ResponsividadeLayout.aplicarFonteEscalada(Lab_UsuarioLogin, fonteLabelBase, fator, 18f);
        ResponsividadeLayout.aplicarFonteEscalada(Lab_SenhaUsuario, fonteLabelBase, fator, 18f);
        ResponsividadeLayout.aplicarFonteEscalada(txt_LoginUsuario, fonteCampoBase, fator, 14f);
        ResponsividadeLayout.aplicarFonteEscalada(txt_SenhaUsuario, fonteCampoBase, fator, 14f);
        ResponsividadeLayout.aplicarFonteEscalada(btn_LoginUsuario, fonteBotaoBase, fator, 16f);

        int larguraCampo = ResponsividadeLayout.escalar(346, fator);
        int alturaCampo = ResponsividadeLayout.escalar(38, fator);
        txt_LoginUsuario.setPreferredSize(new java.awt.Dimension(larguraCampo, alturaCampo));
        txt_SenhaUsuario.setPreferredSize(new java.awt.Dimension(larguraCampo, alturaCampo));

        int larguraBotao = ResponsividadeLayout.escalar(151, fator);
        int alturaBotao = ResponsividadeLayout.escalar(56, fator);
        btn_LoginUsuario.setPreferredSize(new java.awt.Dimension(larguraBotao, alturaBotao));

        pain_CorpoLogin.revalidate();
        pain_CorpoLogin.repaint();
    }

    private void efetuarLogin() {
        String usuario = txt_LoginUsuario.getText().trim();
        String senha = new String(txt_SenhaUsuario.getPassword());

        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "O campo Usuário não pode estar vazio!"
            );
            txt_LoginUsuario.requestFocusInWindow();
            return;
        }

        if (senha.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "O campo Senha não pode estar vazio!"
            );
            txt_SenhaUsuario.requestFocusInWindow();
            return;
        }

        if (usuario.equalsIgnoreCase("Lia") && senha.equals("123")) {
            TelaAgendamento_Cadastro tela3
                    = new TelaAgendamento_Cadastro(usuario);

            tela3.setVisible(true);

            this.dispose();

        } else if (usuario.equalsIgnoreCase("Funcionario")
                && senha.equals("123")) {

            TelaAgendamento_Cadastro tela
                    = new TelaAgendamento_Cadastro("Funcionario");

            tela.setVisible(true);

            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou Senha incorretos!");
            java.awt.EventQueue.invokeLater(() -> {
                txt_LoginUsuario.requestFocusInWindow();
                txt_LoginUsuario.selectAll();

            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pain_CorpoLogin = new javax.swing.JPanel();
        Lab_UsuarioLogin = new javax.swing.JLabel();
        txt_LoginUsuario = new javax.swing.JTextField();
        Lab_SenhaUsuario = new javax.swing.JLabel();
        txt_SenhaUsuario = new javax.swing.JPasswordField();
        btn_LoginUsuario = new javax.swing.JButton();
        Lab_TituloLogin = new javax.swing.JLabel();
        pain_CentralLogin = new javax.swing.JPanel();
        linhaRosa1 = new javax.swing.JPanel();
        linhaRosa2 = new javax.swing.JPanel();
        pain_CabecalhoLogin = new javax.swing.JPanel();
        Lab_CabecalhoLogin = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1024, 768));

        pain_CorpoLogin.setBackground(new java.awt.Color(245, 235, 235));
        pain_CorpoLogin.setMinimumSize(new java.awt.Dimension(1024, 723));
        pain_CorpoLogin.setPreferredSize(new java.awt.Dimension(1024, 723));

        Lab_UsuarioLogin.setFont(new java.awt.Font("Nimbus Roman", 3, 36)); // NOI18N
        Lab_UsuarioLogin.setForeground(new java.awt.Color(140, 70, 70));
        Lab_UsuarioLogin.setText("Usuário");

        txt_LoginUsuario.setBackground(new java.awt.Color(240, 215, 215));
        txt_LoginUsuario.setForeground(new java.awt.Color(240, 215, 215));
        txt_LoginUsuario.setPreferredSize(new java.awt.Dimension(80, 36));

        Lab_SenhaUsuario.setFont(new java.awt.Font("Nimbus Roman", 3, 36)); // NOI18N
        Lab_SenhaUsuario.setForeground(new java.awt.Color(140, 70, 70));
        Lab_SenhaUsuario.setText("Senha");

        txt_SenhaUsuario.setBackground(new java.awt.Color(240, 215, 215));
        txt_SenhaUsuario.setForeground(new java.awt.Color(240, 215, 215));
        txt_SenhaUsuario.setPreferredSize(new java.awt.Dimension(80, 36));

        btn_LoginUsuario.setBackground(new java.awt.Color(248, 149, 149));
        btn_LoginUsuario.setFont(new java.awt.Font("Nimbus Roman", 3, 24)); // NOI18N
        btn_LoginUsuario.setForeground(new java.awt.Color(102, 50, 50));
        btn_LoginUsuario.setText("Entrar");
        btn_LoginUsuario.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btn_LoginUsuario.setMargin(new java.awt.Insets(0, 0, 0, 0));

        Lab_TituloLogin.setFont(new java.awt.Font("Nimbus Roman", 3, 55)); // NOI18N
        Lab_TituloLogin.setForeground(new java.awt.Color(140, 70, 70));
        Lab_TituloLogin.setText("Estética Lia");

        pain_CentralLogin.setBackground(new java.awt.Color(217, 217, 217));
        pain_CentralLogin.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(248, 149, 149)));

        javax.swing.GroupLayout pain_CentralLoginLayout = new javax.swing.GroupLayout(pain_CentralLogin);
        pain_CentralLogin.setLayout(pain_CentralLoginLayout);
        pain_CentralLoginLayout.setHorizontalGroup(
            pain_CentralLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pain_CentralLoginLayout.setVerticalGroup(
            pain_CentralLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 24, Short.MAX_VALUE)
        );

        linhaRosa1.setBackground(new java.awt.Color(248, 149, 149));
        linhaRosa1.setForeground(new java.awt.Color(248, 149, 149));
        linhaRosa1.setMaximumSize(new java.awt.Dimension(32767, 1));
        linhaRosa1.setMinimumSize(new java.awt.Dimension(50, 1));
        linhaRosa1.setPreferredSize(new java.awt.Dimension(800, 1));

        javax.swing.GroupLayout linhaRosa1Layout = new javax.swing.GroupLayout(linhaRosa1);
        linhaRosa1.setLayout(linhaRosa1Layout);
        linhaRosa1Layout.setHorizontalGroup(
            linhaRosa1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        linhaRosa1Layout.setVerticalGroup(
            linhaRosa1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1, Short.MAX_VALUE)
        );

        linhaRosa2.setBackground(new java.awt.Color(248, 149, 149));
        linhaRosa2.setForeground(new java.awt.Color(248, 149, 149));
        linhaRosa2.setMaximumSize(new java.awt.Dimension(32767, 1));
        linhaRosa2.setMinimumSize(new java.awt.Dimension(50, 1));
        linhaRosa2.setPreferredSize(new java.awt.Dimension(800, 1));

        javax.swing.GroupLayout linhaRosa2Layout = new javax.swing.GroupLayout(linhaRosa2);
        linhaRosa2.setLayout(linhaRosa2Layout);
        linhaRosa2Layout.setHorizontalGroup(
            linhaRosa2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        linhaRosa2Layout.setVerticalGroup(
            linhaRosa2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout pain_CorpoLoginLayout = new javax.swing.GroupLayout(pain_CorpoLogin);
        pain_CorpoLogin.setLayout(pain_CorpoLoginLayout);
        pain_CorpoLoginLayout.setHorizontalGroup(
            pain_CorpoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pain_CentralLogin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                .addGroup(pain_CorpoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(linhaRosa1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1018, Short.MAX_VALUE)
                    .addComponent(linhaRosa2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1018, Short.MAX_VALUE)
                    .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                        .addGroup(pain_CorpoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                                .addGap(345, 345, 345)
                                .addGroup(pain_CorpoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_LoginUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 346, Short.MAX_VALUE)
                                    .addComponent(txt_SenhaUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                                .addGap(453, 453, 453)
                                .addComponent(Lab_UsuarioLogin))
                            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                                .addGap(462, 462, 462)
                                .addComponent(Lab_SenhaUsuario))
                            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                                .addGap(387, 387, 387)
                                .addComponent(Lab_TituloLogin)))
                        .addGap(0, 327, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pain_CorpoLoginLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btn_LoginUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(430, 430, 430))
        );
        pain_CorpoLoginLayout.setVerticalGroup(
            pain_CorpoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pain_CorpoLoginLayout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(Lab_TituloLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(linhaRosa1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(pain_CentralLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(linhaRosa2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(Lab_UsuarioLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_LoginUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(Lab_SenhaUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_SenhaUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(btn_LoginUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(104, 104, 104))
        );

        pain_CabecalhoLogin.setBackground(new java.awt.Color(217, 217, 217));
        pain_CabecalhoLogin.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(248, 149, 149)));
        pain_CabecalhoLogin.setMinimumSize(new java.awt.Dimension(1279, 45));
        pain_CabecalhoLogin.setPreferredSize(new java.awt.Dimension(1279, 45));

        Lab_CabecalhoLogin.setFont(new java.awt.Font("Liberation Sans", 3, 12)); // NOI18N
        Lab_CabecalhoLogin.setForeground(new java.awt.Color(102, 50, 50));
        Lab_CabecalhoLogin.setText("Acesso ao Sistema");

        javax.swing.GroupLayout pain_CabecalhoLoginLayout = new javax.swing.GroupLayout(pain_CabecalhoLogin);
        pain_CabecalhoLogin.setLayout(pain_CabecalhoLoginLayout);
        pain_CabecalhoLoginLayout.setHorizontalGroup(
            pain_CabecalhoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pain_CabecalhoLoginLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(Lab_CabecalhoLogin)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pain_CabecalhoLoginLayout.setVerticalGroup(
            pain_CabecalhoLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pain_CabecalhoLoginLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(Lab_CabecalhoLogin)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pain_CorpoLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pain_CabecalhoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 1024, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(pain_CabecalhoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pain_CorpoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Lab_CabecalhoLogin;
    private javax.swing.JLabel Lab_SenhaUsuario;
    private javax.swing.JLabel Lab_TituloLogin;
    private javax.swing.JLabel Lab_UsuarioLogin;
    private javax.swing.JButton btn_LoginUsuario;
    private javax.swing.JPanel linhaRosa1;
    private javax.swing.JPanel linhaRosa2;
    private javax.swing.JPanel pain_CabecalhoLogin;
    private javax.swing.JPanel pain_CentralLogin;
    private javax.swing.JPanel pain_CorpoLogin;
    private javax.swing.JTextField txt_LoginUsuario;
    private javax.swing.JPasswordField txt_SenhaUsuario;
    // End of variables declaration//GEN-END:variables
}
