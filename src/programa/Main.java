package programa;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Locale;

/**
 * Classe principal com a interface visual da calculadora de IMC.
 */
public class Main extends JFrame {

    private static final Color AZUL_PRINCIPAL = new Color(74, 129, 190);
    private static final Color AZUL_ESCURO = new Color(48, 91, 145);
    private static final Color CINZA_CLARO = new Color(224, 229, 238);
    private static final Color CINZA_TABELA = new Color(198, 207, 222);
    private static final Color TEXTO_ESCURO = new Color(28, 37, 50);

    private static final CalculadoraIMCService imcService = new CalculadoraIMCService();

    private final JTextField campoPeso = new JTextField();
    private final JTextField campoAltura = new JTextField();
    private final JLabel textoIMC = new JLabel("IMC: --", SwingConstants.CENTER);
    private final JLabel textoClassificacao = new JLabel("Classificação: informe os dados", SwingConstants.CENTER);
    private final PainelEscalaIMC painelEscalaIMC = new PainelEscalaIMC();

    public Main() {
        configurarJanela();
        montarInterface();
    }

    public static void main(String[] args) {
        configurarAmbiente();
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }

    private static void configurarAmbiente() {
        Locale.setDefault(Locale.US);
    }

    private void configurarJanela() {
        setTitle("Sistema de IMC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 720));
        setLocationRelativeTo(null);
    }

    private void montarInterface() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(18, 18));
        painelPrincipal.setBackground(Color.WHITE);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        painelPrincipal.add(criarCabecalho(), BorderLayout.NORTH);
        painelPrincipal.add(criarConteudo(), BorderLayout.CENTER);
        painelPrincipal.add(criarRodapeResultado(), BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(AZUL_PRINCIPAL);
        painel.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel titulo = new JLabel("Calculadora de IMC");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel subtitulo = new JLabel("Informe peso e altura para ver a classificação visual");
        subtitulo.setForeground(new Color(235, 242, 252));
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);

        painel.add(textos, BorderLayout.WEST);
        return painel;
    }

    private JPanel criarConteudo() {
        JPanel painel = new JPanel(new BorderLayout(18, 18));
        painel.setOpaque(false);

        painel.add(criarFormulario(), BorderLayout.NORTH);
        painel.add(painelEscalaIMC, BorderLayout.CENTER);
        painel.add(criarTabelaReferencia(), BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarFormulario() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(CINZA_CLARO);
        painel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 8, 0, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        configurarCampo(campoPeso);
        configurarCampo(campoAltura);

        gbc.gridx = 0;
        painel.add(criarRotulo("Peso (kg)"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        painel.add(campoPeso, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        painel.add(criarRotulo("Altura (m)"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 1;
        painel.add(campoAltura, gbc);

        JButton botaoCalcular = new JButton("Calcular IMC");
        botaoCalcular.setBackground(AZUL_PRINCIPAL);
        botaoCalcular.setForeground(Color.WHITE);
        botaoCalcular.setFocusPainted(false);
        botaoCalcular.setFont(new Font("Arial", Font.BOLD, 15));
        botaoCalcular.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        botaoCalcular.addActionListener(evento -> calcularIMC());

        gbc.gridx = 4;
        gbc.weightx = 0;
        painel.add(botaoCalcular, gbc);

        return painel;
    }

    private JLabel criarRotulo(String texto) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setForeground(TEXTO_ESCURO);
        rotulo.setFont(new Font("Arial", Font.BOLD, 15));
        return rotulo;
    }

    private void configurarCampo(JTextField campo) {
        campo.setFont(new Font("Arial", Font.PLAIN, 16));
        campo.setPreferredSize(new Dimension(130, 38));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(170, 184, 203)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }

    private JPanel criarTabelaReferencia() {
        JPanel tabela = new JPanel(new GridBagLayout());
        tabela.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;

        adicionarCelula(tabela, gbc, 0, 0, "IMC", AZUL_PRINCIPAL, Color.WHITE, true);
        adicionarCelula(tabela, gbc, 1, 0, "Classificação", AZUL_PRINCIPAL, Color.WHITE, true);

        CategoriaIMC[] categorias = CategoriaIMC.values();
        for (int i = 0; i < categorias.length; i++) {
            CategoriaIMC categoria = categorias[i];
            Color fundoDescricao = i % 2 == 0 ? CINZA_TABELA : CINZA_CLARO;
            adicionarCelula(tabela, gbc, 0, i + 1, categoria.getFaixa(), AZUL_PRINCIPAL, Color.WHITE, true);
            adicionarCelula(tabela, gbc, 1, i + 1, categoria.getDescricao(), fundoDescricao, Color.BLACK, false);
        }

        return tabela;
    }

    private void adicionarCelula(JPanel tabela, GridBagConstraints gbc, int coluna, int linha, String texto, Color fundo, Color corTexto, boolean negrito) {
        JLabel celula = new JLabel(texto, SwingConstants.CENTER);
        celula.setOpaque(true);
        celula.setBackground(fundo);
        celula.setForeground(corTexto);
        celula.setFont(new Font("Arial", negrito ? Font.BOLD : Font.PLAIN, 16));
        celula.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        celula.setPreferredSize(new Dimension(coluna == 0 ? 250 : 420, 38));

        gbc.gridx = coluna;
        gbc.gridy = linha;
        gbc.weightx = coluna == 0 ? 0.36 : 0.64;
        tabela.add(celula, gbc);
    }

    private JPanel criarRodapeResultado() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 8));
        painel.setBackground(AZUL_ESCURO);
        painel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        textoIMC.setForeground(Color.WHITE);
        textoIMC.setFont(new Font("Arial", Font.BOLD, 24));
        textoClassificacao.setForeground(Color.WHITE);
        textoClassificacao.setFont(new Font("Arial", Font.BOLD, 20));

        painel.add(textoIMC);
        painel.add(Box.createHorizontalStrut(20));
        painel.add(textoClassificacao);
        return painel;
    }

    private void calcularIMC() {
        try {
            double peso = lerNumero(campoPeso.getText(), "peso");
            double altura = lerNumero(campoAltura.getText(), "altura");
            double imc = imcService.calcular(peso, altura);
            CategoriaIMC categoria = imcService.obterCategoria(imc);

            textoIMC.setText(String.format("IMC: %.2f", imc));
            textoClassificacao.setText("Classificação: " + categoria.getDescricao());
            painelEscalaIMC.selecionarCategoria(categoria);
        } catch (IllegalArgumentException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Dados inválidos", JOptionPane.WARNING_MESSAGE);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double lerNumero(String texto, String nomeCampo) {
        String valorTratado = texto.trim().replace(",", ".");
        if (valorTratado.isEmpty()) {
            throw new IllegalArgumentException("Informe o valor de " + nomeCampo + ".");
        }

        try {
            return Double.parseDouble(valorTratado);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Digite um número válido para " + nomeCampo + ".");
        }
    }
}
