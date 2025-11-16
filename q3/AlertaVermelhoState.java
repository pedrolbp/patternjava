package q3;


public class AlertaVermelhoState implements PlantState {
    @Override
    public void monitorar(NuclearPlant plant) {
        // REGRA: ALERTA_VERMELHO → EMERGENCIA: se sistema de resfriamento falhar
        // Esta é a única transição de saída, prevenindo transições circulares perigosas.
        if (!plant.isSistemaResfriamentoOk()) {
            plant.setState(new EmergenciaState());
            System.out.println("Transição: ALERTA_VERMELHO -> EMERGENCIA");
        }
        // Não há transição de volta para Amarelo para evitar oscilação perigosa.
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        System.out.println("ERRO: Não é possível entrar em manutenção durante um alerta vermelho.");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        System.out.println("A usina não está em manutenção.");
    }
}
