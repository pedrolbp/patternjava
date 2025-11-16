package q3;


public class OperacaoNormalState implements PlantState {
    @Override
    public void monitorar(NuclearPlant plant) {
        // REGRA: OPERACAO_NORMAL → ALERTA_AMARELO: se temperatura > 300°C
        if (plant.getTemperatura() > 300) {
            plant.setState(new AlertaAmareloState());
            plant.setTempoEmAlertaAmarelo(System.currentTimeMillis()); // Marca o tempo de entrada
            System.out.println("Transição: OPERACAO_NORMAL -> ALERTA_AMARELO");
        }
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        System.out.println("ERRO: Não é possível entrar em manutenção durante a operação normal. Desligue a usina primeiro.");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        System.out.println("A usina não está em manutenção.");
    }
}
