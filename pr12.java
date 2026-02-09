import java.util.Scanner;
public class pr12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please input a number: ");
        int number = sc.nextInt();

        int ge = number % 10;
        int shi = number /10 %10;
        int bai = number / 100 % 10;
        int qian = number / 1000 % 10;
        
        boolean result = ge == qian && shi == bai;
        System.out.println(result);
    }
}
