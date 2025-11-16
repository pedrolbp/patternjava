package q4;

import java.util.concurrent.*;


public abstract class AbstractValidator {
    protected AbstractValidator next;
    private final int timeoutMs;

    public AbstractValidator(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public AbstractValidator setNext(AbstractValidator next) {
        this.next = next;
        return next;
    }

    /**
     * Método principal que controla a execução na cadeia.
     */
    public void validar(ValidationContext context) {
        // 1. Implementação do "Circuit Breaker": interrompe a cadeia após 3 falhas.
        if (context.getContadorFalhas() >= 3) {
            System.out.println("[Circuit Breaker] Limite de falhas atingido. Interrompendo a cadeia de validação.");
            return;
        }

        // 2. Implementação de timeout individual para cada validador.
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Boolean> future = executor.submit(() -> executarValidacao(context));

        try {
            boolean sucesso = future.get(timeoutMs, TimeUnit.MILLISECONDS);
            if (!sucesso) {
                context.adicionarErro(this.getClass().getSimpleName() + ": Validação falhou.");
            }
        } catch (TimeoutException e) {
            future.cancel(true); // Interrompe a thread
            context.adicionarErro(this.getClass().getSimpleName() + ": Timeout de " + timeoutMs + "ms excedido.");
        } catch (Exception e) {
            context.adicionarErro(this.getClass().getSimpleName() + ": Erro inesperado - " + e.getMessage());
        } finally {
            executor.shutdownNow();
        }

        // 3. Chama o próximo validador na cadeia, se houver.
        if (next != null) {
            next.validar(context);
        }
    }

    /**
     * Método abstrato onde cada validador concreto implementa sua lógica específica.
     * @return true se a validação passou, false caso contrário.
     */
    protected abstract boolean executarValidacao(ValidationContext context);
}
