package q3;


public class EmergenciaState implements PlantState {
    @Override
    public void monitorar(NuclearPlant plant) {
        // Estado de emergência é terminal. Nenhuma transição automática ocorre.
        System.out.println("ESTADO DE EMERGÊNCIA. Ações automáticas bloqueadas. Evacuação necessária.");
    }

    @Override
    public void entrarManutencao(NuclearPlant plant) {
        System.out.println("ERRO: A usina está em estado de EMERGÊNCIA. Manutenção não é possível.");
    }

    @Override
    public void sairManutencao(NuclearPlant plant) {
        System.out.println("A usina não está em manutenção.");
    }
}
