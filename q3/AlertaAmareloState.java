package q3;

public class AlertaAmareloState implements PlantState {
    @Override
    public void monitorar(NuclearPlant plant) {
        // Transição de volta para normal se a temperatura baixar
        if (plant.getTemperatura() <= 300) {
            plant.setState(new OperacaoNormalState());
            System.out.println("Transição: ALERTA_AMARELO -> OPERACAO_NORMAL (bidirecional)");
            return;
        }

        // REGRA: ALERTA_AMARELO → ALERTA_VERMELHO: se temperatura > 400°C por mais de 30 segundos
        long tempoAtual = System.currentTimeMillis();
        long tempoNoEstado = (tempoAtual - plant.getTempoEmAlertaAmarelo()) / 1000; // em segundos

        if (plant.getTemperatura() > 400 && tempoNoEstado > 30) {
            plant.setState(new AlertaVermelhoState());
            System.out.println("Transição: ALERTA_AMARELO -> ALERTA_VERMELHO");
        }
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        System.out.println("ERRO: Não é possível entrar em manutenção durante um alerta.");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        System.out.println("A usina não está em manutenção.");
    }
}
