package programa;

/**
 * Enum que representa as categorias de IMC e suas faixas de valores.
 * Esta abordagem facilita a manutenção e evita o uso de literais espalhados pelo código.
 */
public enum CategoriaIMC {
    ABAIXO_DO_PESO(0, 18.5, "Abaixo do Normal", "18,5 ou menos", "abaixo do peso"),
    PESO_IDEAL(18.5, 25.0, "Normal", "Entre 18,6 e 24,9", "Peso ideal (parabéns)"),
    LEVEMENTE_ACIMA(25.0, 30.0, "Sobrepeso", "Entre 25,0 e 29,9", "Levemente acima do peso"),
    OBESIDADE_I(30.0, 35.0, "Obesidade grau I", "Entre 30,0 e 34,9", "Obesidade grau I"),
    OBESIDADE_II(35.0, 40.0, "Obesidade grau II", "Entre 35,0 e 39,9", "Obesidade grau II (severa)"),
    OBESIDADE_III(40.0, Double.MAX_VALUE, "Obesidade grau III", "Acima de 40,0", "Obesidade III (mórbida)");

    private final double limiteInferior;
    private final double limiteSuperior;
    private final String titulo;
    private final String faixa;
    private final String descricao;

    CategoriaIMC(double limiteInferior, double limiteSuperior, String titulo, String faixa, String descricao) {
        this.limiteInferior = limiteInferior;
        this.limiteSuperior = limiteSuperior;
        this.titulo = titulo;
        this.faixa = faixa;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getFaixa() {
        return faixa;
    }

    /**
     * Identifica a categoria baseada no valor numérico do IMC.
     */
    public static CategoriaIMC daFaixa(double imc) {
        for (CategoriaIMC categoria : values()) {
            if (imc >= categoria.limiteInferior && imc < categoria.limiteSuperior) {
                return categoria;
            }
        }
        return OBESIDADE_III; // Fallback para valores >= 40
    }
}
