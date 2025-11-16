package q1;

public class ExpectedShortfall implements RiskAnalysisStrategy {
    @Override
    public void calculate(FinancialContext context) {
        // Cálculo dummy para o algoritmo Expected Shortfall.
        System.out.println("Executando cálculo de risco: Expected Shortfall (ES).");
        System.out.println("Contexto utilizado: " + context);
        System.out.println("Resultado: Perda esperada em cenários extremos calculada em Y.");
        System.out.println("---");
    }
}