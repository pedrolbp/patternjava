package q3;


public class ManutencaoState implements PlantState {
    // Guarda o estado anterior para poder retornar a ele.
    private final PlantState estadoAnterior;

    public ManutencaoState(PlantState estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    @Override
    public void monitorar(NuclearPlant plant) {
        System.out.println("Usina em MANUTENÇÃO. Monitoramento de regras de negócio desativado.");
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        System.out.println("A usina já está em manutenção.");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        // Retorna ao estado em que estava antes de entrar em manutenção.
        plant.setState(estadoAnterior);
        System.out.println("Transição: MANUTENCAO -> " + estadoAnterior.getClass().getSimpleName().replace("State", "").toUpperCase());
    }
}
