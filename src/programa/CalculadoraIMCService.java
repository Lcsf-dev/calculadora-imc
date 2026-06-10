package programa;

/**
 * Classe de serviço responsável pela lógica de negócio do IMC.
 * Segue o princípio da responsabilidade única (SRP).
 */
public class CalculadoraIMCService {

    /**
     * Calcula o IMC com base no peso e altura.
     * @throws IllegalArgumentException se altura for zero ou negativa.
     */
    public double calcular(double peso, double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero.");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
        return peso / (altura * altura);
    }

    /**
     * Retorna a classificação textual do IMC.
     */
    public String obterDescricao(double imc) {
        return CategoriaIMC.daFaixa(imc).getDescricao();
    }

    /**
     * Retorna a categoria completa do IMC para uso em interfaces visuais.
     */
    public CategoriaIMC obterCategoria(double imc) {
        return CategoriaIMC.daFaixa(imc);
    }
}
