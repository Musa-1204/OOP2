package hogwarts;
public class Harry extends Wizard{
    @Override
    void castSpell(){
        super.name = "anos";
        super.age = 200;
        super.house = 5;
        super.magic = "Zaman ve mekan bukme";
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
