public class pr {
    public static void main(String[] args) {
        int MyAttack = 220;
        int Defense = 85;
        double blood = 1012.5;
        double skill = 1.2;
        int OtherAttack = 210;
        int OtherDefense = 80;
        double OtherBlood = 1223.3;
        double OtherSkill = 1.3;
        double damage1 = MyAttack - OtherDefense;
        System.out.println("我攻击对方，对对方造成" + damage1 + "伤害，对方还剩余" + (OtherBlood - damage1) + "血量");
        OtherBlood = OtherBlood - damage1;
        double damage2 = MyAttack * skill - OtherDefense;
        OtherBlood = OtherBlood - damage2;
        System.out.println(OtherBlood);
        
    }
}
