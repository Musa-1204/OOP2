package hogwarts;

public class Wizard {
    String name;
    int age;
    int house;
    String magic;

    void castSpell(){
        if(age <= 0){
            System.out.println("Yanlis melumat");
        }
        if (house <= 0){
            System.out.println("Yanlis melumat");
        }
    }
}
