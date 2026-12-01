package village.characters.humanoids;

import village.interfaces.Worker;
import village.characters.Humanoid;


public class PostalElf extends Humanoid implements Worker {

    public PostalElf(String name, String gender, int age){

        super(name, gender, age);

    }

    @Override
    public void makeSound(){
        System.out.println("*- Secoue son baluchons rempli de cadeaux -*");
    }


    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5);
    }

}
