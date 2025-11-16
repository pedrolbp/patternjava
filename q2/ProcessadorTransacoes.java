package q2;


public interface ProcessadorTransacoes {
    /**
     * Autoriza uma transação usando parâmetros modernos e fortemente tipados.
     * @param cartao O número do cartão.
     * @param valor O valor da transação.
     * @param moeda A moeda da transação (ex: "BRL", "USD").
     * @return Um objeto de resposta moderno e estruturado.
     */
    RespostaAutorizacao autorizar(String cartao, double valor, String moeda);
}