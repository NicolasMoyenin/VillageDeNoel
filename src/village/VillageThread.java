package village;


/**
 * Thread de suivi périodique permettant d'observer l'état du village
 * à intervalles réguliers pendant l'exécution.
 *
 * @author Nicolas & Aurèle
 */


public class VillageThread extends Thread {

    private final Village village;
    private final int ticks;
    private final long delayMilliS;


    /**
     * Construit un thread de surveillance pour un village donné.
     *
     * @param village     le village à observer
     * @param ticks       le nombre d'itérations d'observation à effectuer
     * @param delayMilliS la pause en millisecondes entre deux observations
     */

    public VillageThread(Village village, int ticks, long delayMilliS) {
        this.village = village;
        this.ticks = ticks;
        this.delayMilliS = delayMilliS;
    }


    /**
     * Exécute la boucle d'observation du village avec une pause entre chaque étape.
     */

    @Override
    public void run() {
        for (int i = 0; i < ticks; i++) {
            if(village != null) {
                village.displayCharacterCount();
            }

            try {
                Thread.sleep(delayMilliS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}