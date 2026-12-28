package hogwarts;

public class Hermino extends Wizard{
    @Override
    void castSpell(){
        super.name = "Akuto";
        super.age = 20;
        super.house = 6;
        super.magic = "Realliqi manitpule etmek";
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
