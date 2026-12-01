package village.characters;


//NOTE : les LLM (tel que Gemini) ont grandement aidé surtout au niveau de certains calculs ou des explications de certaines fonctions.
import village.model.Food;

public abstract class Character {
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
    public abstract void makeSound();

    // 2) Se déplacer (si le personnage pas en repos)
    public void move() {
        if (!resting) {
            System.out.println(name + " moves around the village.");
        } else {
            System.out.println(name + " is resting and cannot move.");
        }
    }

    // 3) Se restaurer : Seulement si pas en repos (faim augmente par la meme occasion)
    public void eat(Food food) {
        if (!resting && food != null) {
            this.hunger = Math.max(0, this.hunger - food.getNutritionalValue());
            System.out.println("**Crunch-crunch-crunch-crunch... Burp.**");
            System.out.println(name + " ate and their hunger decreased.");
        } else {
            System.out.println(name + " cannot eat (resting or invalid food).");
        }
    }

    // 4) Se reposer/se mettre en activité
    public void changeRestState(boolean resting) {
        this.resting = resting;
        if (resting) {
            System.out.println(name + " goes to rest.");
        } else {
            System.out.println(name + " gets back to work.");
        }
    }

    // 5) Baisser/augmenter magie de Noël
    public void modifyChristmasMagic(int delta) {
        this.christmasMagic = Math.max(0, this.christmasMagic + delta);
    }


    public void modifyHunger(int delta) {
        this.hunger = Math.max(0, this.hunger + delta);
    }

    public void modifyFatigue(int delta) {
        this.fatigue = Math.max(0, this.fatigue + delta);
    }


    // Getters et Setters
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public int getHunger() {
        return hunger;
    }

    public int getFatigue() {
        return fatigue;
    }

    public boolean isResting() {
        return resting;
    }

    public int getChristmasMagic() {
        return christmasMagic;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public boolean isNoisy() {
        return noisy;
    }

    public void setNoisy(boolean noisy) {
        this.noisy = noisy;
    }

    protected void setChristmasMagic(int x) {
        this.christmasMagic = Math.max(0, x);
    }

    @Override
    public String toString(){
        return name;
    }
}
