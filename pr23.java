import java.util.Scanner;

public class pr23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        System.out.println(x);
        double y = sc.nextDouble();
        System.out.println(y);
        if (x == 0 && y == 0){
            System.out.println("原点");
        } else if (x > 0 && y > 0){
            System.out.println("第一象限");
        } else if (x == 0){
            System.out.println("y轴上");
        } else if (y == 0){
            System.out.println("x轴上");
        } else if(x < 0 && y > 0){
            System.out.println("第二象限");
        } else if (x > 0 && y < 0){
            System.out.println("第四象限");
        } else if (x < 0 && y < 0){
            System.out.println("第三象限");
        }
    }
}
