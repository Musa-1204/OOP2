package task;

public class Dog extends Animal{
    @Override
    void makeSound(){
        super.name = "dog";
        System.out.println(name);
        System.out.println("It hurmek isdeyir hurecek?");
    }
}
