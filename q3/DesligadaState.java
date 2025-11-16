package q3;

public class DesligadaState implements PlantState {
    @Override
    public void monitorar(NuclearPlant plant) {
        // A usina desligada pode ser ligada se a temperatura estiver baixa.
        if (plant.getTemperatura() < 100) {
            plant.setState(new OperacaoNormalState());
            System.out.println("Transição: DESLIGADA -> OPERACAO_NORMAL");
        }
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        plant.setState(new ManutencaoState(this)); // Salva o estado anterior
        System.out.println("Transição: DESLIGADA -> MANUTENCAO");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        System.out.println("A usina já não está em manutenção.");
    }
}
