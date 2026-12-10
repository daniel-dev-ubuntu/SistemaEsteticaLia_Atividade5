package br.com.esteticalia.util;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class ResponsividadeLayout {

    private static final int LARGURA_REFERENCIA = 844;
    private static final int ALTURA_REFERENCIA = 723;

    private ResponsividadeLayout() {
    }

    public static void configurarJanelaMaximizada(
            JFrame frame,
            String titulo,
            int larguraMinima,
            int alturaMinima,
            int operacaoFechamento
    ) {
        frame.setTitle(titulo);
        frame.setMinimumSize(new Dimension(larguraMinima, alturaMinima));
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(operacaoFechamento);
        frame.setLocationRelativeTo(null);
    }

    public static void configurarJanelaFixaCentralizada(
            JFrame frame,
            String titulo,
            int largura,
            int altura,
            Color corFundo
    ) {
        frame.setTitle(titulo);
        frame.getContentPane().setBackground(corFundo);
        frame.setSize(largura, altura);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
    }

    public static JPanel criarPainelDireitoComCabecalho(
            JPanel painelCabecalho,
            JPanel painelCorpo,
            int alturaCabecalho,
            Color corCabecalho,
            Color corBordaInferior,
            Color corCorpo
    ) {
        JPanel painelDireito = new JPanel(new BorderLayout());

        painelCabecalho.setLayout(new BorderLayout());
        painelCabecalho.setBackground(corCabecalho);
        painelCabecalho.setPreferredSize(new Dimension(0, alturaCabecalho));
        if (corBordaInferior != null) {
            painelCabecalho.setBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, corBordaInferior)
            );
        }

        painelCorpo.setLayout(null);
        painelCorpo.setBackground(corCorpo);

        painelDireito.add(painelCabecalho, BorderLayout.NORTH);
        painelDireito.add(painelCorpo, BorderLayout.CENTER);

        return painelDireito;
    }

    public static int larguraUtil(JComponent painel) {
        return painel != null && painel.getWidth() > 0 ? painel.getWidth() : LARGURA_REFERENCIA;
    }

    public static int alturaUtil(JComponent painel) {
        return painel != null && painel.getHeight() > 0 ? painel.getHeight() : ALTURA_REFERENCIA;
    }

    public static int calcularOffsetX(int larguraPainel, int larguraBloco, int margemMinima) {
        return Math.max(margemMinima, (larguraPainel - larguraBloco) / 2);
    }

    public static void ajustarTabela(
            JScrollPane scroll,
            JComponent painelCorpo,
            int margemX,
            int yTabela,
            int margemInferior,
            int larguraMinima,
            int alturaMinima
    ) {
        if (scroll == null || painelCorpo == null) {
            return;
        }
        int w = larguraUtil(painelCorpo);
        int h = alturaUtil(painelCorpo);

        int largura = Math.max(larguraMinima, w - (margemX * 2));
        int altura = Math.max(alturaMinima, h - yTabela - margemInferior);
        scroll.setBounds(margemX, yTabela, largura, altura);
    }

    public static void aoRedimensionar(JComponent painel, Runnable acao) {
        if (painel == null || acao == null) {
            return;
        }
        painel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                acao.run();
            }
        });
    }

    public static void exibirMaximizada(JFrame frame) {
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }

    public static double calcularFatorEscala(Component componente, int larguraBase, int alturaBase) {
        if (componente == null) {
            return 1.0;
        }
        int w = componente.getWidth();
        int h = componente.getHeight();
        if (w <= 0 || h <= 0) {
            return 1.0;
        }
        double escalaW = (double) w / larguraBase;
        double escalaH = (double) h / alturaBase;
        double fator = Math.min(escalaW, escalaH);
        // Limites de segurança para não ficar minúsculo nem gigante demais
        return Math.max(0.8, Math.min(fator, 1.5));
    }

    public static void aplicarFonteEscalada(Component componente, Font fonteBase, double fatorEscala, float tamanhoMinimo) {
        if (componente == null || fonteBase == null) {
            return;
        }
        float novoTamanho = Math.max(tamanhoMinimo, (float) Math.round(fonteBase.getSize2D() * fatorEscala));
        componente.setFont(fonteBase.deriveFont(novoTamanho));
    }

    public static int escalar(int valorBase, double fatorEscala) {
        return Math.max(1, (int) Math.round(valorBase * fatorEscala));
    }
}
