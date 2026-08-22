package br.com.esteticalia.sistemaesteticalia;

import br.com.esteticalia.view.TelaLogin;

public class SistemaEsteticaLia {

    public static void main(String[] args) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info
                    : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar o LookAndFeel Nimbus: " + e.getMessage());
        }

        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
