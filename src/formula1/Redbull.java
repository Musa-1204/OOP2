package formula1;

public class Redbull extends Racer{
    @Override
    void race(){
        super.name = "Max Vestappen";
        super.team = "Oracle Red Bull Racing ";
        super.carModel = "Red Bull RB22";
        super.speed = 320.6;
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
