package q4;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


public class ValidationContext {
    private final DocumentoFiscal documento;
    private final List<String> erros = new ArrayList<>();
    private int falhas = 0;
    private final Stack<RollbackCommand> rollbackCommands = new Stack<>();

    public ValidationContext(DocumentoFiscal documento) {
        this.documento = documento;
    }

    public DocumentoFiscal getDocumento() {
        return documento;
    }

    public void adicionarErro(String erro) {
        this.erros.add(erro);
        this.falhas++;
    }

    public List<String> getErros() {
        return erros;
    }

    public int getContadorFalhas() {
        return falhas;
    }

    public boolean temErros() {
        return !erros.isEmpty();
    }

    public void adicionarComandoRollback(RollbackCommand command) {
        rollbackCommands.push(command);
    }


    public void executarRollbacks() {
        System.out.println("[Contexto] Iniciando rollbacks devido a falha na cadeia...");
        while (!rollbackCommands.isEmpty()) {
            rollbackCommands.pop().executar();
        }
    }
}
