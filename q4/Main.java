package q4;

public class Main {

    public static void main(String[] args) {
        // Cenário 1: Tudo passa com sucesso.
        System.out.println("--- CENÁRIO 1: Validação com Sucesso ---");
        DocumentoFiscal doc1 = new DocumentoFiscal("<NFe>...</NFe>", "123");
        ValidationContext ctx1 = new ValidationContext(doc1);
        AbstractValidator chain1 = construirCadeia(false); // Sefaz não vai falhar
        chain1.validar(ctx1);
        finalizarValidacao(ctx1);

        // Cenário 2: Falha na SEFAZ, acionando o rollback do banco de dados.
        System.out.println("\n--- CENÁRIO 2: Falha na SEFAZ com Rollback ---");
        DocumentoFiscal doc2 = new DocumentoFiscal("<NFe>...</NFe>", "456");
        ValidationContext ctx2 = new ValidationContext(doc2);
        AbstractValidator chain2 = construirCadeia(true); // Força a falha na SEFAZ
        chain2.validar(ctx2);
        finalizarValidacao(ctx2);

        // Cenário 3: Falha no primeiro validador, pulando os validadores condicionais.
        System.out.println("\n--- CENÁRIO 3: Falha no Schema XML ---");
        DocumentoFiscal doc3 = new DocumentoFiscal("<XmlInvalido/>", "789");
        ValidationContext ctx3 = new ValidationContext(doc3);
        AbstractValidator chain3 = construirCadeia(false);
        chain3.validar(ctx3);
        finalizarValidacao(ctx3);

        // Cenário 4: Múltiplas falhas para acionar o Circuit Breaker.
        System.out.println("\n--- CENÁRIO 4: Circuit Breaker Acionado ---");
        // Para simular 3 falhas, vamos criar validadores que sempre falham.
        AbstractValidator v1 = new XmlSchemaValidator(1000);
        AbstractValidator v2 = new AbstractValidator(1000) {
            protected boolean executarValidacao(ValidationContext context) { return false; }
        };
        AbstractValidator v3 = new AbstractValidator(1000) {
            protected boolean executarValidacao(ValidationContext context) { return false; }
        };
        AbstractValidator v4 = new SefazValidator(1000, false); // Este não deve ser executado
        v1.setNext(v2).setNext(v3).setNext(v4);

        DocumentoFiscal doc4 = new DocumentoFiscal("<NFe>...</NFe>", "999");
        ValidationContext ctx4 = new ValidationContext(doc4);
        v1.validar(ctx4);
        finalizarValidacao(ctx4);
    }

    /**
     * Helper para construir a cadeia de validadores.
     */
    private static AbstractValidator construirCadeia(boolean falhaSefaz) {
        // Timeouts individuais para cada validador
        AbstractValidator v1 = new XmlSchemaValidator(1000);
        AbstractValidator v2 = new CertificateValidator(1500);
        AbstractValidator v3 = new DatabaseValidator(1000);
        AbstractValidator v4 = new FiscalRulesValidator(1000);
        AbstractValidator v5 = new SefazValidator(2000, falhaSefaz);

        // Monta a cadeia: v1 -> v2 -> v3 -> v4 -> v5
        v1.setNext(v2).setNext(v3).setNext(v4).setNext(v5);
        
        return v1;
    }

    /**
     * Helper para finalizar a validação e executar rollbacks se necessário.
     */
    private static void finalizarValidacao(ValidationContext context) {
        System.out.println("\n[Resultado Final] Validação do " + context.getDocumento() + " concluída.");
        if (context.temErros()) {
            System.out.println("Erros encontrados: " + context.getErros().size());
            context.getErros().forEach(System.out::println);
            // Se a validação falhou, executa os comandos de rollback.
            context.executarRollbacks();
        } else {
            System.out.println("Documento APROVADO com sucesso.");
        }
        System.out.println("----------------------------------------");
    }
}
