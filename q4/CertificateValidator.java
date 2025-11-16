package q4;


public class CertificateValidator extends AbstractValidator {

    public CertificateValidator(int timeoutMs) {
        super(timeoutMs);
    }

    @Override
    protected boolean executarValidacao(ValidationContext context) {
        System.out.println("[Validador] Verificando Certificado Digital...");
        // Lógica dummy: sempre passa
        System.out.println("... Certificado Digital OK.");
        return true;
    }
}
