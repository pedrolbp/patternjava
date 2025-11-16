package q1;

public class RiskProcessor {
    private RiskAnalysisStrategy strategy;
    private final FinancialContext context;

    public RiskProcessor(FinancialContext context) {
        this.context = context;
    }

    /**
     * Altera a estratégia de cálculo de risco em tempo de execução.
     * @param strategy A nova estratégia a ser utilizada.
     */
    public void setStrategy(RiskAnalysisStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Executa o processamento de risco usando a estratégia atualmente configurada.
     */
    public void processRisk() {
        if (strategy == null) {
            System.out.println("Nenhuma estratégia de análise de risco foi definida.");
            return;
        }
        // Delega a execução para o objeto strategy.
        strategy.calculate(context);
    }
}