package formula1;

public class Main {
    public static void main(String[] args) {
        Ferrari ferrari = new Ferrari();
        ferrari.race();
        System.out.println();

        Mercedes mercedes = new Mercedes();
        mercedes.race();
        System.out.println();

        Redbull redbull = new Redbull();
        redbull.race();
    }
}
