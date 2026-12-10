package village;


/**
 * Thread de suivi périodique permettant d'observer l'état du village
 * à intervalles réguliers pendant l'exécution.
 *
 * @author Nicolas & Aurèle
 */


public class VillageThread implements Runnable {

    private final String name;
    private final Village village;
    private final int ticks;
    private final long delayMilliS;


    /**
     * Construit un thread de surveillance pour un village donné.
     *
     * @param name        le nom de la tâche
     * @param village     le village à observer
     * @param ticks       le nombre d'itérations d'observation à effectuer
     * @param delayMilliS la pause en millisecondes entre deux observations
     */

    public VillageThread(String name,Village village, int ticks, long delayMilliS) {
        this.name = name;
        this.village = village;
        this.ticks = ticks;
        this.delayMilliS = delayMilliS;
    }

    /**
     * Effectue une observation ponctuelle du village en affichant le nom
     * de la tâche et le nombre total de personnages présents.
     */

    public void checkVillageOnce() {
        if(village != null){
            System.out.println("Nom de la tâche actuelle : "+ name);
            village.displayCharacterCount();
        }
    }




    /**
     * Exécute la boucle d'observation du village avec une pause entre chaque étape.
     */
    @Override
    public void run() {
        for (int i = 0; i < ticks; i++) {
            checkVillageOnce();

            try {
                Thread.sleep(delayMilliS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}