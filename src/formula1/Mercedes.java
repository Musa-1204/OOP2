package formula1;

public class Mercedes extends Racer{
    @Override
    void race(){
        super.name = "Lewis Hamilton";
        super.team = "Mercedes-AMG Petronas";
        super.carModel = "Mercedes-AMG F1 W17";
        super.speed = 322.6;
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
