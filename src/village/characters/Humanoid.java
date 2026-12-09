package village.characters;

/**
 * Définit un humanoïde du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public abstract non-sealed class Humanoid extends Character {

    private boolean atWork = false;

    /**
     * Constructeur de la classe Humanoid.
     *
     * @param name le nom de l'humanoïde
     * @param gender le genre de l'humanoïde
     * @param age l'âge de l'humanoïde
     */
    public Humanoid(String name, String gender, int age){
        super(name, gender, age);
    }

    /**
     * Indique si l'humanoïde est au travail.
     *
     * @return true s'il est au travail, false sinon
     */
    public boolean isAtWork(){
        return atWork;
    }

    /**
     * Définit si l'humanoïde est au travail.
     *
     * @param atWork true s'il est au travail, false sinon
     */
    public void setAtWork(boolean atWork){
        this.atWork = atWork;
    }
}
