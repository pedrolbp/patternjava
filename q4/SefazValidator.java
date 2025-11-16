package q4;


public class SefazValidator extends AbstractValidator {

    private boolean deveFalhar;

    public SefazValidator(int timeoutMs, boolean deveFalhar) {
        super(timeoutMs);
        this.deveFalhar = deveFalhar;
    }

    @Override
    public void validar(ValidationContext context) {
        // Implementação da validação condicional
        if (context.temErros()) {
            System.out.println("[Validador] Pulando consulta à SEFAZ devido a erros anteriores.");
            if (next != null) {
                next.validar(context);
            }
            return;
        }
        super.validar(context);
    }

    @Override
    protected boolean executarValidacao(ValidationContext context) {
        System.out.println("[Validador] Consultando serviço da SEFAZ...");
        // Simula uma chamada de rede que pode demorar
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (deveFalhar) {
            System.out.println("... ERRO: SEFAZ retornou erro de autorização.");
            return false;
        }

        System.out.println("... Consulta SEFAZ OK.");
        return true;
    }
}
