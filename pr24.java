import java.util.Scanner;

public class pr24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the time");
        int week = sc.nextInt();
        switch(week){
            case 1:
                System.out.println("run");
                break;
            case 2:
                System.out.println("Swim");
                break;
            case 3:
                System.out.println("walk");
                break;
            case 4:
                System.out.println("bicycle");
                break;
            case 5:
                System.out.println("boxing");
                break;
            case 6:
                System.out.println("climb");
                break;
            case 7:
                System.out.println("have a big lunch");
                break;
            default:
                System.out.println("没有这个星期");
                break;
        }
    }
}
