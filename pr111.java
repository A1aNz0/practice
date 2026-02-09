import java.util.Scanner;
public class pr111 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please choice a whole number: ");
        int number = sc.nextInt();


        boolean result = number <= 1 | number >= 11;
        System.out.println(result);
    }
}