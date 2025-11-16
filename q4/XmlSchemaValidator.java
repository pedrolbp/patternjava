package q4;

public class XmlSchemaValidator extends AbstractValidator {

    public XmlSchemaValidator(int timeoutMs) {
        super(timeoutMs);
    }

    @Override
    protected boolean executarValidacao(ValidationContext context) {
        System.out.println("[Validador] Verificando Schema XML...");
        String xml = context.getDocumento().getConteudoXml();
        // Lógica dummy: falha se o XML não contiver "<NFe>"
        boolean isValid = xml.contains("<NFe>");
        if(isValid) System.out.println("... Schema XML OK.");
        return isValid;
    }
}
