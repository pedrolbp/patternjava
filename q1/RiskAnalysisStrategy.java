package q1;

public interface RiskAnalysisStrategy {
    /**
     * Executa o cálculo de risco com base no contexto financeiro fornecido.
     * @param context O contexto com os dados necessários para o cálculo.
     */
    void calculate(FinancialContext context);
}