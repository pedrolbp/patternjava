package q3;


public class NuclearPlant {
    private PlantState currentState;

    // Parâmetros físicos da usina
    private double temperatura;
    private double pressao;
    private boolean sistemaResfriamentoOk;
    private long tempoEmAlertaAmarelo; // Timestamp de quando entrou em alerta amarelo

    public NuclearPlant() {
        // Estado inicial da usina
        this.currentState = new DesligadaState();
        this.temperatura = 25.0;
        this.pressao = 1.0;
        this.sistemaResfriamentoOk = true;
        this.tempoEmAlertaAmarelo = 0;
        System.out.println("Usina criada. Estado inicial: DESLIGADA");
    }

    public void setState(PlantState state) {
        this.currentState = state;
    }

    public void monitorar() {
        currentState.monitorar(this);
    }

    public void entrarManutencao() {
        currentState.entrarManutencao(this);
    }

    public void sairManutencao() {
        currentState.sairManutencao(this);
    }

    // Getters e Setters para os parâmetros
    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
        System.out.println(">> Parâmetro alterado: Temperatura agora é " + temperatura + "°C");
        monitorar(); // Reavalia o estado após mudança
    }

    public boolean isSistemaResfriamentoOk() {
        return sistemaResfriamentoOk;
    }

    public void setSistemaResfriamentoOk(boolean sistemaResfriamentoOk) {
        this.sistemaResfriamentoOk = sistemaResfriamentoOk;
        System.out.println(">> Parâmetro alterado: Sistema de resfriamento OK? " + sistemaResfriamentoOk);
        monitorar(); // Reavalia o estado após mudança
    }
    
    public long getTempoEmAlertaAmarelo() {
        return tempoEmAlertaAmarelo;
    }

    public void setTempoEmAlertaAmarelo(long tempoEmAlertaAmarelo) {
        this.tempoEmAlertaAmarelo = tempoEmAlertaAmarelo;
    }
}
