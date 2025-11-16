package q2;

public class Main {
    public static void main(String[] args) {
        // O cliente moderno só conhece a interface ProcessadorTransacoes.
        // Ele não sabe (e não precisa saber) da existência do SistemaBancarioLegado.

        // 1. Instanciamos o sistema legado e o "envolvemos" com o adaptador.
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorSistemaBancario(sistemaLegado);

        System.out.println("--- Iniciando Transação 1 (BRL) ---");
        // 2. O cliente chama o método da interface moderna.
        RespostaAutorizacao resposta1 = processador.autorizar("1234-5678-9012-3456", 250.75, "BRL");
        // 3. O cliente recebe uma resposta no formato moderno.
        System.out.println("[Cliente Moderno] Resposta recebida: " + resposta1);
        if (resposta1.isAprovada()) {
            System.out.println("[Cliente Moderno] Transação aprovada com código: " + resposta1.getCodigoAutorizacao());
        } else {
            System.out.println("[Cliente Moderno] Transação recusada.");
        }

        System.out.println("\n--- Iniciando Transação 2 (USD) ---");
        RespostaAutorizacao resposta2 = processador.autorizar("9876-5432-1098-7654", 120.00, "USD");
        System.out.println("[Cliente Moderno] Resposta recebida: " + resposta2);
        if (resposta2.isAprovada()) {
            System.out.println("[Cliente Moderno] Transação aprovada com código: " + resposta2.getCodigoAutorizacao());
        } else {
            System.out.println("[Cliente Moderno] Transação recusada.");
        }
    }
}