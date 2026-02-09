import java.util.Scanner;

public class pr5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number: ");
        int num1 = sc.nextInt();
        System.out.println(num1);
        System.out.println("Please enter another number: " );
        int num2 = sc.nextInt();
        System.out.println(num2);

        int result = num1 + num2;
        System.out.println(result);
    }
    
}
