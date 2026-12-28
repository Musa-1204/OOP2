package task;

public class Snake extends Animal{
    @Override
    void makeSound(){
        super.name = "Snake";
        System.out.println(name);
        System.out.println("\nZinqirovlu ilan ses cixardir tehlukelidir...");
    }
}
