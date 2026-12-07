package br.com.esteticalia.util;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class CoresProjeto {

    // Extraídos diretamente da paleta oficial do projeto
    public static final Color BORDO = Color.decode("#663232");         // Textos, rótulos e títulos
    public static final Color ROSA = Color.decode("#F89595");          // Botões em destaque e bordas
    public static final Color ROSA_SUAVE = Color.decode("#E1D3D3");    // Fundo do Menu Lateral
    public static final Color FUNDO_OFF_WHITE = Color.decode("#FFFFFF"); // Fundo dos painéis e janelas
    public static final Color CINZA = Color.decode("#D9D9D9");         // Cabeçalho e fundo de tabelas
    public static final Color GRADE_TABELA = new Color(180, 180, 180);
    public static final Color ENTRADA_TEXTO = new Color(16, 130, 35);
    public static final Color SAIDA_TEXTO = new Color(210, 25, 25);
    public static final Color SALDO_TEXTO = new Color(20, 75, 235);
    
    public static void aplicarGradeTabela(JTable tabela) {
        tabela.setShowHorizontalLines(true);
        tabela.setShowVerticalLines(true);
        tabela.setGridColor(GRADE_TABELA);
        tabela.setIntercellSpacing(new Dimension(1, 1));
    }

    public static DefaultTableCellRenderer criarRendererStatus() {
        Color fundoPago = new Color(185, 235, 198);
        Color textoPago = new Color(10, 70, 25);

        Color fundoCancelado = new Color(252, 205, 205);
        Color textoCancelado = new Color(125, 20, 25);

        Color fundoPendente = new Color(255, 224, 130);
        Color textoPendente = new Color(95, 50, 0);

        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = value == null ? "" : value.toString().trim().toLowerCase();

                if ("pago".equals(status)) {
                    return estilizarCelula(this, "Pago", fundoPago, textoPago, isSelected);
                }
                if ("cancelado".equals(status)) {
                    return estilizarCelula(this, "Cancelado", fundoCancelado, textoCancelado, isSelected);
                }
                return estilizarCelula(this, "Pendente", fundoPendente, textoPendente, isSelected);
            }
        };
    }

    public static DefaultTableCellRenderer criarRendererStatus(
            String valorPositivo, String rotuloPositivo, String rotuloNegativo,
            Color fundoPositivo, Color textoPositivo,
            Color fundoNegativo, Color textoNegativo) {

        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String textoAtual = value == null ? "" : value.toString().trim();
                boolean positivo = valorPositivo != null && valorPositivo.equalsIgnoreCase(textoAtual);

                if (positivo) {
                    return estilizarCelula(this, rotuloPositivo, fundoPositivo, textoPositivo, isSelected);
                }
                return estilizarCelula(this, rotuloNegativo, fundoNegativo, textoNegativo, isSelected);
            }
        };
    }
    
    public static DefaultTableCellRenderer criarRendererStatusProfissional() {
        Color fundoAtiva = new Color(185, 235, 198);     // Verde suave
        Color textoAtiva = new Color(10, 70, 25);

        Color fundoFerias = new Color(187, 222, 251);    // Azul suave
        Color textoFerias = new Color(13, 60, 115);

        Color fundoLicenca = new Color(255, 224, 130);   // Âmbar suave
        Color textoLicenca = new Color(95, 50, 0);

        Color fundoDesligada = new Color(252, 205, 205); // Vermelho suave
        Color textoDesligada = new Color(125, 20, 25);

        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = value == null ? "" : value.toString().trim().toLowerCase();

                if ("ativa".equals(status)) {
                    return estilizarCelula(this, "Ativa", fundoAtiva, textoAtiva, isSelected);
                }
                if ("férias".equals(status) || "ferias".equals(status)) {
                    return estilizarCelula(this, "Férias", fundoFerias, textoFerias, isSelected);
                }
                if ("licença".equals(status) || "licenca".equals(status)) {
                    return estilizarCelula(this, "Licença", fundoLicenca, textoLicenca, isSelected);
                }
                return estilizarCelula(this, "Desligada", fundoDesligada, textoDesligada, isSelected);
            }
        };
    }

    private static Component estilizarCelula(DefaultTableCellRenderer renderer,
            String rotulo, Color fundo, Color texto, boolean isSelected) {

        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        renderer.setOpaque(true);
        renderer.setText(rotulo);

        Font base = renderer.getFont();
        renderer.setFont(new Font(base.getName(), Font.BOLD, base.getSize() + 1));

        if (!isSelected) {
            renderer.setBackground(fundo);
            renderer.setForeground(texto);
        }
        return renderer;
    }
    
    
}
