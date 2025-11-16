package q2;


public class RespostaAutorizacao {
    private final boolean aprovada;
    private final String codigoAutorizacao;

    public RespostaAutorizacao(boolean aprovada, String codigoAutorizacao) {
        this.aprovada = aprovada;
        this.codigoAutorizacao = codigoAutorizacao;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public String getCodigoAutorizacao() {
        return codigoAutorizacao;
    }

    @Override
    public String toString() {
        return "RespostaAutorizacao{" +
                "aprovada=" + aprovada +
                ", codigoAutorizacao='" + codigoAutorizacao + "'" +
                '}';
    }
}
