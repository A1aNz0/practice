import java.util.Scanner;

public class pr16 {
    public static void main(String[] args) {
    
        int hp = 100;

        System.out.println("please enter a hurt of hero");
        Scanner sc = new Scanner(System.in);
        int hurt = sc.nextInt();
        if (hurt <= 0){
            hurt = 0;
        }
        hp = hp - hurt;
        if (hp <= 0){
            hp = 1;
        }
        
        System.out.println("now the hp is: " + hp);

        System.out.println("recover ");
        int recover = sc.nextInt();
        hp = hp + recover;
        if(hp > 100){
            hp = 100;
        }
        System.out.println("Now hp is: " + hp);
        
    }
}
