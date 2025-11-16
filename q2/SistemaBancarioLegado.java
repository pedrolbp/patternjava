package q2;

import java.util.HashMap;
import java.util.UUID;

public class SistemaBancarioLegado {

    /**
     * Processa uma transação usando um mapa de parâmetros genéricos.
     * @param parametros Um HashMap contendo os dados da transação.
     * @return Um HashMap com o resultado da transação.
     */
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("[Legado] Recebendo transação com parâmetros: " + parametros);

        // O sistema legado exige campos que o sistema moderno não fornece diretamente.
        if (!parametros.containsKey("id_dispositivo")) {
            System.out.println("[Legado] ERRO: Campo obrigatório 'id_dispositivo' não fornecido.");
            throw new IllegalArgumentException("Parâmetro 'id_dispositivo' é obrigatório.");
        }

        // Simula o processamento
        boolean sucesso = Math.random() > 0.1; // 90% de chance de sucesso
        String status = sucesso ? "APROVADA" : "RECUSADA";
        String codigoAutorizacao = sucesso ? UUID.randomUUID().toString().substring(0, 8) : null;

        HashMap<String, Object> resposta = new HashMap<>();
        resposta.put("status_transacao", status);
        resposta.put("codigo_autorizacao", codigoAutorizacao);
        resposta.put("data_processamento", System.currentTimeMillis());

        System.out.println("[Legado] Enviando resposta: " + resposta);
        return resposta;
    }
}
