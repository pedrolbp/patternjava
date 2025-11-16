package q1;


public class ValueAtRisk implements RiskAnalysisStrategy {
    @Override
    public void calculate(FinancialContext context) {
        // Cálculo dummy para o algoritmo Value at Risk.
        System.out.println("Executando cálculo de risco: Value at Risk (VaR).");
        System.out.println("Contexto utilizado: " + context);
        System.out.println("Resultado: Risco de mercado calculado em X.");
        System.out.println("---");
    }
}