package q1;

public class Main {
    public static void main(String[] args) {
        // 1. Cria um contexto financeiro complexo com múltiplos parâmetros.
        FinancialContext context = new FinancialContext();
        context.addParameter("portifolioId", "PF001");
        context.addParameter("taxaJuros", 0.05);
        context.addParameter("volatilidade", 0.2);
        context.addParameter("periodo", "12M");

        // 2. Cria o processador de risco, que atuará como cliente das estratégias.
        RiskProcessor processor = new RiskProcessor(context);

        System.out.println("Iniciando processamento de risco...");

        // 3. Define e utiliza a primeira estratégia: Value at Risk.
        System.out.println("\nNecessidade de negócio: Calcular o Value at Risk.");
        processor.setStrategy(new ValueAtRisk());
        processor.processRisk();

        // 4. Altera a estratégia dinamicamente em tempo de execução.
        System.out.println("\nNecessidade de negócio: Avaliar perdas em cenários extremos (Expected Shortfall).");
        processor.setStrategy(new ExpectedShortfall());
        processor.processRisk();

        // 5. Altera a estratégia novamente.
        System.out.println("\nNecessidade de negócio: Realizar teste de estresse no portfólio.");
        processor.setStrategy(new StressTesting());
        processor.processRisk();

        System.out.println("Processamento de risco finalizado.");
    }
}