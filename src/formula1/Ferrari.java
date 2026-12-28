package formula1;

public class Ferrari extends Racer{
    @Override
    void race(){
        super.name = "Charlers Leclerc";
        super.team = "Scuderia Ferrari HP";
        super.carModel = "Ferrari SF-26";
        super.speed = 325.5;
        System.out.println("Adi: "+name);
        System.out.println("Komanda adi: "+team);
        System.out.println("Masin modeli: "+carModel);
        if (speed < 0){
            System.out.println("Yanlis melumat");
        } else if (speed == 0) {
            System.out.println("Masin terpenmeyib");
        }else {
            System.out.println("Sureti: "+speed);
        }
    }
}
