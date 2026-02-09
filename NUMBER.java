import java.util.Scanner;

public class NUMBER {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your number");
        int number = sc.nextInt();
        System.out.println(number);
        int ge = number % 10;
        System.out.println(ge);
        
        int shi = number /10 % 10;
        System.out.println(shi);

        int bai = number / 100 % 10;
        System.out.println(bai);

        int qian = number / 1000 % 10;
        System.out.println(qian);

    }
}
