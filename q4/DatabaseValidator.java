package q4;

import java.util.HashSet;
import java.util.Set;


public class DatabaseValidator extends AbstractValidator {
    // Simula uma tabela de banco de dados para números de NF-e
    private static final Set<String> dbNumerosNFe = new HashSet<>();

    public DatabaseValidator(int timeoutMs) {
        super(timeoutMs);
    }

    @Override
    protected boolean executarValidacao(ValidationContext context) {
        System.out.println("[Validador] Verificando duplicidade no Banco de Dados...");
        String numero = context.getDocumento().getNumero();

        if (dbNumerosNFe.contains(numero)) {
            System.out.println("... ERRO: Documento com número " + numero + " já existe.");
            return false; // Falha na validação
        }

        // Se não existe, insere o número e cria um comando de rollback.
        System.out.println("... Inserindo número " + numero + " no DB e preparando para rollback.");
        dbNumerosNFe.add(numero);
        context.adicionarComandoRollback(new RollbackInsercaoDbCommand(numero));
        
        System.out.println("... Verificação de duplicidade OK.");
        return true;
    }

    /**
     * Implementação do padrão Command para a operação de rollback.
     * É uma classe interna para manter a coesão.
     */
    private static class RollbackInsercaoDbCommand implements RollbackCommand {
        private final String numeroNFe;

        public RollbackInsercaoDbCommand(String numeroNFe) {
            this.numeroNFe = numeroNFe;
        }

        @Override
        public void executar() {
            System.out.println("[Rollback] Removendo número de NFe '" + numeroNFe + "' do banco de dados.");
            DatabaseValidator.dbNumerosNFe.remove(numeroNFe);
        }
    }
}
