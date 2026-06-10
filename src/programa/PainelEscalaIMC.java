package programa;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.RoundRectangle2D;

public class PainelEscalaIMC extends JPanel {

    private static final Color COR_TEXTO = new Color(20, 54, 48);
    private static final Color COR_FAIXA = new Color(230, 226, 220);
    private static final Color COR_DESTAQUE = new Color(74, 129, 190);
    private static final Color[] CORES_CATEGORIAS = {
            new Color(0, 194, 211),
            new Color(0, 220, 110),
            new Color(255, 226, 69),
            new Color(255, 132, 0),
            new Color(255, 132, 96),
            new Color(255, 89, 55)
    };

    private CategoriaIMC categoriaSelecionada;

    public PainelEscalaIMC() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(860, 360));
    }

    public void selecionarCategoria(CategoriaIMC categoriaSelecionada) {
        this.categoriaSelecionada = categoriaSelecionada;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graficos) {
        super.paintComponent(graficos);

        Graphics2D g2 = (Graphics2D) graficos.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        CategoriaIMC[] categorias = CategoriaIMC.values();
        int margem = 24;
        int espaco = 16;
        int larguraItem = Math.max(96, (getWidth() - margem * 2 - espaco * (categorias.length - 1)) / categorias.length);
        int alturaCartao = 84;
        int yCartao = getHeight() - alturaCartao - 18;

        for (int indice = 0; indice < categorias.length; indice++) {
            CategoriaIMC categoria = categorias[indice];
            int x = margem + indice * (larguraItem + espaco);
            boolean selecionada = categoria == categoriaSelecionada;
            double escala = selecionada ? 1.08 : 1.0;

            if (selecionada) {
                g2.setColor(new Color(74, 129, 190, 45));
                g2.fill(new RoundRectangle2D.Double(x - 8, 16, larguraItem + 16, getHeight() - 30, 18, 18));
                g2.setColor(COR_DESTAQUE);
                g2.setStroke(new BasicStroke(3f));
                g2.draw(new RoundRectangle2D.Double(x - 8, 16, larguraItem + 16, getHeight() - 30, 18, 18));
            }

            desenharSilhueta(g2, x + larguraItem / 2, yCartao - 14, categoria, escala);
            desenharCartao(g2, x, yCartao, larguraItem, alturaCartao, categoria, selecionada);
        }

        g2.dispose();
    }

    private void desenharSilhueta(Graphics2D g2, int centroX, int baseY, CategoriaIMC categoria, double escala) {
        int indice = categoria.ordinal();
        double larguraCorpo = (36 + indice * 8) * escala;
        double larguraQuadril = (28 + indice * 7) * escala;
        double alturaCorpo = (154 - Math.min(indice, 2) * 8 + Math.max(0, indice - 2) * 3) * escala;
        double cabeca = (30 + indice * 2) * escala;
        double yCabeca = baseY - alturaCorpo - cabeca - 4;
        double ombroY = yCabeca + cabeca + 16 * escala;
        double cinturaY = baseY - 82 * escala;
        double quadrilY = baseY - 58 * escala;

        g2.setColor(obterCorCategoria(categoria));

        g2.fill(new Ellipse2D.Double(centroX - cabeca / 2, yCabeca, cabeca, cabeca));

        GeneralPath tronco = new GeneralPath();
        tronco.moveTo(centroX - larguraCorpo / 2, ombroY);
        tronco.curveTo(centroX - larguraCorpo * 0.70, ombroY + 30 * escala, centroX - larguraQuadril * 0.56, cinturaY, centroX - larguraQuadril / 2, quadrilY);
        tronco.lineTo(centroX - larguraQuadril * 0.20, baseY);
        tronco.lineTo(centroX + larguraQuadril * 0.20, baseY);
        tronco.lineTo(centroX + larguraQuadril / 2, quadrilY);
        tronco.curveTo(centroX + larguraQuadril * 0.56, cinturaY, centroX + larguraCorpo * 0.70, ombroY + 30 * escala, centroX + larguraCorpo / 2, ombroY);
        tronco.closePath();
        g2.fill(tronco);

        double bracoLargura = Math.max(8, (8 + indice * 1.5) * escala);
        GeneralPath bracoEsquerdo = new GeneralPath();
        bracoEsquerdo.moveTo(centroX - larguraCorpo / 2 + 2 * escala, ombroY + 8 * escala);
        bracoEsquerdo.curveTo(centroX - larguraCorpo / 2 - 14 * escala, ombroY + 50 * escala, centroX - larguraCorpo / 2 - 16 * escala, baseY - 70 * escala, centroX - larguraCorpo / 2 - 10 * escala, baseY - 42 * escala);
        bracoEsquerdo.lineTo(centroX - larguraCorpo / 2 - 10 * escala + bracoLargura, baseY - 40 * escala);
        bracoEsquerdo.curveTo(centroX - larguraCorpo / 2 - 5 * escala, baseY - 70 * escala, centroX - larguraCorpo / 2 + 8 * escala, ombroY + 55 * escala, centroX - larguraCorpo / 2 + 13 * escala, ombroY + 12 * escala);
        bracoEsquerdo.closePath();
        g2.fill(bracoEsquerdo);

        GeneralPath bracoDireito = new GeneralPath();
        bracoDireito.moveTo(centroX + larguraCorpo / 2 - 2 * escala, ombroY + 8 * escala);
        bracoDireito.curveTo(centroX + larguraCorpo / 2 + 14 * escala, ombroY + 50 * escala, centroX + larguraCorpo / 2 + 16 * escala, baseY - 70 * escala, centroX + larguraCorpo / 2 + 10 * escala, baseY - 42 * escala);
        bracoDireito.lineTo(centroX + larguraCorpo / 2 + 10 * escala - bracoLargura, baseY - 40 * escala);
        bracoDireito.curveTo(centroX + larguraCorpo / 2 + 5 * escala, baseY - 70 * escala, centroX + larguraCorpo / 2 - 8 * escala, ombroY + 55 * escala, centroX + larguraCorpo / 2 - 13 * escala, ombroY + 12 * escala);
        bracoDireito.closePath();
        g2.fill(bracoDireito);

        int larguraPerna = (int) Math.max(12, (13 + indice * 2) * escala);
        g2.fillRoundRect((int) (centroX - larguraPerna - 5 * escala), (int) quadrilY, larguraPerna, (int) (baseY - quadrilY), 12, 12);
        g2.fillRoundRect((int) (centroX + 5 * escala), (int) quadrilY, larguraPerna, (int) (baseY - quadrilY), 12, 12);
    }

    private void desenharCartao(Graphics2D g2, int x, int y, int largura, int altura, CategoriaIMC categoria, boolean selecionada) {
        g2.setColor(obterCorCategoria(categoria));
        g2.fillRect(x, y, largura, altura / 2);
        g2.setColor(COR_FAIXA);
        g2.fillRect(x, y + altura / 2, largura, altura / 2);

        if (selecionada) {
            g2.setColor(COR_DESTAQUE);
            g2.setStroke(new BasicStroke(3f));
            g2.drawRect(x, y, largura, altura);
        }

        g2.setColor(COR_TEXTO);
        desenharTextoCentralizado(g2, categoria.getTitulo(), x, y + 12, largura, new Font("Arial", Font.BOLD, largura < 118 ? 12 : 15));
        desenharTextoCentralizado(g2, categoria.getFaixa(), x, y + altura / 2 + 15, largura, new Font("Arial", Font.BOLD, largura < 118 ? 10 : 12));
    }

    private void desenharTextoCentralizado(Graphics2D g2, String texto, int x, int y, int largura, Font fonteInicial) {
        Font fonte = fonteInicial;
        FontMetrics metricas = g2.getFontMetrics(fonte);

        while (metricas.stringWidth(texto) > largura - 10 && fonte.getSize() > 9) {
            fonte = fonte.deriveFont((float) fonte.getSize() - 1);
            metricas = g2.getFontMetrics(fonte);
        }

        g2.setFont(fonte);
        int textoX = x + (largura - metricas.stringWidth(texto)) / 2;
        g2.drawString(texto, textoX, y + metricas.getAscent());
    }

    private Color obterCorCategoria(CategoriaIMC categoria) {
        return CORES_CATEGORIAS[categoria.ordinal()];
    }
}
