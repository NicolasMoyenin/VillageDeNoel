package village.characters;

import village.model.Food;

/**
 * Définit un personnage du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public abstract sealed class Character permits Creature,Humanoid {
    //caractéristiques des personnages.
    private String name;
    private String gender;
    private int age;
    private int hunger;          // Indicateur de faim
    private int fatigue;       // Indicateur de fatigue
    private boolean resting;   // Permet de savoir s'il se repose ou non
    private int christmasMagic;   // Indicateur de magie de Noel
    private boolean alive = true;
    private boolean noisy = false;

    /**
     * Constructeur de la classe Character.
     *
     * @param name le nom du personnage
     * @param gender le genre du personnage
     * @param age l'âge du personnage
     */
    public Character(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hunger = 0;         // 0 = pas faim
        this.fatigue = 0;      // 0 = pas fatigué
        this.resting = false;  // True par défaut
        this.christmasMagic = 50; // Valeur de départ
    }

    // 1) Emettre son (abstrait) : chaque sous-classe criera ou chantera différemment
    /**
     * Émet le son caractéristique du personnage.
     */
    public abstract void makeSound();

    // 2) Se déplacer (si le personnage pas en repos)
    /**
     * Déplace le personnage s'il n'est pas en repos.
     */
    public void move() {
        if (!resting) {
            System.out.println(name + " se déplace dans le village.");
        } else {
            System.out.println(name + " se repose et ne peut pas se déplacer.");
        }
    }

    // 3) Se restaurer : Seulement si pas en repos (faim augmente par la meme occasion)
    /**
     * Restaure le personnage avec la nourriture donnée s'il n'est pas en repos.
     *
     * @param food la nourriture consommée
     */
    public void eat(Food food) {
        if (!resting && food != null) {
            this.hunger = Math.max(0, this.hunger - food.getNutritionalValue());
            System.out.println("**Crouic-crouic-crouic-crouic... Burp.**");
            System.out.println(name + " a mangé et sa faim réduit.");
        } else {
            System.out.println(name + " ne peut pas manger (en train de se reposer ou nourriture invalide).");
        }
    }

    // 4) Se reposer/se mettre en activité
    /**
     * Modifie l'état de repos du personnage.
     *
     * @param resting true pour mettre au repos, false pour reprendre l'activité
     */
    public void changeRestState(boolean resting) {
        this.resting = resting;
        if (resting) {
            System.out.println(name + " va se reposer.");
        } else {
            System.out.println(name + " se remet en activité.");
        }
    }

    // 5) Baisser/augmenter magie de Noël
    /**
     * Modifie la magie de Noël du personnage.
     *
     * @param delta la variation de magie de Noël
     */
    public void modifyChristmasMagic(int delta) {
        this.christmasMagic = Math.max(0, this.christmasMagic + delta);
    }


    /**
     * Modifie le niveau de faim du personnage.
     *
     * @param delta la variation de faim
     */
    public void modifyHunger(int delta) {
        this.hunger = Math.max(0, this.hunger + delta);
    }

    /**
     * Modifie le niveau de fatigue du personnage.
     *
     * @param delta la variation de fatigue
     */
    public void modifyFatigue(int delta) {
        this.fatigue = Math.max(0, this.fatigue + delta);
    }


    // Getters et Setters
    /**
     * Retourne le nom du personnage.
     *
     * @return le nom du personnage
     */
    public String getName() {
        return name;
    }

    /**
     * Retourne le genre du personnage.
     *
     * @return le genre du personnage
     */
    public String getGender() {
        return gender;
    }

    /**
     * Retourne l'âge du personnage.
     *
     * @return l'âge du personnage
     */
    public int getAge() {
        return age;
    }

    /**
     * Retourne le niveau de faim du personnage.
     *
     * @return le niveau de faim
     */
    public int getHunger() {
        return hunger;
    }

    /**
     * Retourne le niveau de fatigue du personnage.
     *
     * @return le niveau de fatigue
     */
    public int getFatigue() {
        return fatigue;
    }

    /**
     * Indique si le personnage est en repos.
     *
     * @return true s'il se repose, false sinon
     */
    public boolean isResting() {
        return resting;
    }

    /**
     * Retourne la magie de Noël du personnage.
     *
     * @return la magie de Noël
     */
    public int getChristmasMagic() {
        return christmasMagic;
    }

    /**
     * Indique si le personnage est en vie.
     *
     * @return true s'il est en vie, false sinon
     */
    public boolean isAlive() {
        return alive;
    }

    /**
     * Définit si le personnage est en vie.
     *
     * @param alive le nouvel état de vie
     */
    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    /**
     * Indique si le personnage est bruyant.
     *
     * @return true s'il est bruyant, false sinon
     */
    public boolean isNoisy() {
        return noisy;
    }

    /**
     * Définit si le personnage est bruyant.
     *
     * @param noisy true pour le rendre bruyant, false sinon
     */
    public void setNoisy(boolean noisy) {
        this.noisy = noisy;
    }

    /**
     * Définit la magie de Noël du personnage.
     *
     * @param x la nouvelle valeur de magie de Noël
     */
    protected void setChristmasMagic(int x) {
        this.christmasMagic = Math.max(0, x);
    }

    /**
     * Retourne une représentation textuelle du personnage.
     *
     * @return le nom du personnage
     */
    @Override
    public String toString(){
        return name;
    }
}
