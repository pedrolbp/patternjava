package q3;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        NuclearPlant plant = new NuclearPlant();

        System.out.println("\n--- Simulação de Operação Normal ---");
        plant.setTemperatura(80); // Isso vai disparar a transição para OPERACAO_NORMAL

        System.out.println("\n--- Simulação de Alerta Amarelo ---");
        plant.setTemperatura(350); // Transição para ALERTA_AMARELO

        System.out.println("\n--- Simulação de Alerta Vermelho ---");
        System.out.println("Temperatura sobe para 410°C, mas por menos de 30s. Estado não deve mudar.");
        plant.setTemperatura(410);
        Thread.sleep(15 * 1000); // Espera 15 segundos
        plant.monitorar(); // Força uma nova verificação, nada acontece
        
        System.out.println("\nEsperando mais 20 segundos (total > 30s)...");
        Thread.sleep(20 * 1000); // Espera mais 20 segundos
        plant.monitorar(); // Agora a transição para ALERTA_VERMELHO deve ocorrer

        System.out.println("\n--- Simulação de Emergência ---");
        System.out.println("O sistema de resfriamento falha!");
        plant.setSistemaResfriamentoOk(false); // Transição para EMERGENCIA

        System.out.println("\n--- Tentativas de mudança em estado de Emergência ---");
        plant.setTemperatura(100); // Nenhuma mudança de estado deve ocorrer
        plant.monitorar();

        System.out.println("\n\n--- Nova Usina para Teste de Manutenção ---");
        NuclearPlant plant2 = new NuclearPlant();
        
        System.out.println("\n--- Entrando em Manutenção ---");
        plant2.entrarManutencao();
        plant2.setTemperatura(400); // Nenhuma regra é aplicada
        plant2.monitorar();

        System.out.println("\n--- Saindo da Manutenção ---");
        plant2.sairManutencao();
        plant2.monitorar(); // Usina volta a operar sob as regras normais
    }
}
