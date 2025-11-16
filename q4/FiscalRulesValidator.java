package q4;

public class FiscalRulesValidator extends AbstractValidator {

    public FiscalRulesValidator(int timeoutMs) {
        super(timeoutMs);
    }

    @Override
    public void validar(ValidationContext context) {
        // Implementação da validação condicional
        if (context.temErros()) {
            System.out.println("[Validador] Pulando Validador de Regras Fiscais devido a erros anteriores.");
            // Chama o próximo da cadeia mesmo assim, para que a cadeia continue
            if (next != null) {
                next.validar(context);
            }
            return;
        }
        // Se não houver erros, executa a validação normal.
        super.validar(context);
    }

    @Override
    protected boolean executarValidacao(ValidationContext context) {
        System.out.println("[Validador] Verificando Regras Fiscais (cálculo de impostos)...");
        // Lógica dummy: sempre passa
        System.out.println("... Regras Fiscais OK.");
        return true;
    }
}
