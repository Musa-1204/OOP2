package hogwarts;

public class Draco extends Wizard{
    @Override
    void castSpell(){
        super.name = "Velvet";
        super.age = 40;
        super.house = 7;
        super.magic = "Varolu silmek";
        System.out.println("Adi: "+name);
        if(age <= 0){
            System.out.println("Yanlis melumat");
        }
        else{
            System.out.println("Yasi: "+age);
        }
        if (house <= 0){
            System.out.println("Yanlis melumat");
        }else{
            System.out.println("Ev nomresi: "+house);
        }
        System.out.println("Super gucu: "+magic);

    }
}
