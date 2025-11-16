package q1;


public class StressTesting implements RiskAnalysisStrategy {
    @Override
    public void calculate(FinancialContext context) {
        // Cálculo dummy para o algoritmo Stress Testing.
        System.out.println("Executando cálculo de risco: Stress Testing.");
        System.out.println("Contexto utilizado: " + context);
        System.out.println("Resultado: Resiliência do portfólio a choques de mercado avaliada como Z.");
        System.out.println("---");
    }
}