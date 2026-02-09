import java.util.Scanner;
public class pr3 {
    public static void main(String[] args) {
        double weight = 130;
        double height = 1.85;
        double bmi = weight / (height * height);
        System.out.println(bmi); 
        double fa = 23.9;
        double nature = fa *(height * height);
        System.out.println(nature);
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Please enter your name");
        String name = sc.next();
        System.out.println("Hello" + " " + name);
    }
}
