import java.util.Scanner;
public class pr10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        double z = sc.nextDouble();
        System.out.println("My height is:  " + z);
        double c = sc.nextDouble();
        System.out.println("c height is:  " + c);
        
            boolean result = z >= c;
            System.out.println(result);
            
    }
}
