package q4;


public class DocumentoFiscal {
    private final String conteudoXml;
    private final String numero;

    public DocumentoFiscal(String conteudoXml, String numero) {
        this.conteudoXml = conteudoXml;
        this.numero = numero;
    }

    public String getConteudoXml() {
        return conteudoXml;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "DocumentoFiscal{"
                + "numero='" + numero + "'"
                + '}';
    }
}
