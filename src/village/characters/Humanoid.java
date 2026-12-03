package village.characters;

public abstract non-sealed class Humanoid extends Character {

    private boolean atWork = false;

    public Humanoid(String name, String gender, int age){
        super(name, gender, age);
    }

    public boolean isAtWork(){
        return atWork;
    }

    public void setAtWork(boolean atWork){
        this.atWork = atWork;
    }
}
