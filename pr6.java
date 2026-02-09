import java.util.Scanner;

public class pr6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your weight: ");
        double weight = sc.nextDouble();
        System.out.println("Please Enter your height: ");
        double height = sc.nextDouble();

        double bmi = weight / (height*height);
        System.out.println(bmi);
    }
}
