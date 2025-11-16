package q3;


public interface PlantState {
    /**
     * Método que verifica as condições atuais da usina e realiza transições de estado.
     * @param plant O objeto de contexto (a usina) que possui este estado.
     */
    void monitorar(NuclearPlant plant);

    /**
     * Coloca a usina em modo de manutenção.
     * @param plant O objeto de contexto.
     */
    void entrarManutencao(NuclearPlant plant);

    /**
     * Retira a usina do modo de manutenção.
     * @param plant O objeto de contexto.
     */
    void sairManutencao(NuclearPlant plant);
}
