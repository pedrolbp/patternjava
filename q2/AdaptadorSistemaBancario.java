package q2;

import java.util.HashMap;


public class AdaptadorSistemaBancario implements ProcessadorTransacoes {
    private final SistemaBancarioLegado sistemaLegado;

    public AdaptadorSistemaBancario(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public RespostaAutorizacao autorizar(String cartao, double valor, String moeda) {
        System.out.println("[Adaptador] Recebida requisição moderna. Convertendo para o formato legado...");

        // 1. Converter a requisição moderna para o formato do legado (HashMap).
        HashMap<String, Object> parametrosLegado = new HashMap<>();
        parametrosLegado.put("numero_cartao", cartao);
        parametrosLegado.put("valor_total", valor);
        
        // Tratamento da restrição de codificação de moedas.
        parametrosLegado.put("codigo_moeda", converterMoedaParaCodigo(moeda));

        // Adicionar tratamento para campos obrigatórios do legado que não existem na interface moderna.
        // Aqui, adicionamos um valor padrão para 'id_dispositivo'.
        parametrosLegado.put("id_dispositivo", "TERMINAL_WEB_001");

        // 2. Chamar o método do sistema legado.
        HashMap<String, Object> respostaLegado = sistemaLegado.processarTransacao(parametrosLegado);

        // 3. Converter a resposta do legado (bidirecional) para o formato moderno.
        System.out.println("[Adaptador] Recebida resposta legada. Convertendo para o formato moderno...");
        return converterRespostaLegada(respostaLegado);
    }

    /**
     * Converte o código da moeda (String) para o formato numérico do legado.
     */
    private int converterMoedaParaCodigo(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0; // Código para moeda desconhecida
        }
    }

    /**
     * Converte o HashMap de resposta do legado para um objeto RespostaAutorizacao.
     */
    private RespostaAutorizacao converterRespostaLegada(HashMap<String, Object> respostaLegado) {
        boolean aprovada = "APROVADA".equals(respostaLegado.get("status_transacao"));
        String codigo = (String) respostaLegado.get("codigo_autorizacao");
        return new RespostaAutorizacao(aprovada, codigo);
    }
}