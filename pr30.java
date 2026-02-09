import java.util.Scanner;

public class pr30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字: ");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数字: ");
        int num2 = sc.nextInt();
        
        int max = num1 > num2 ? num1 : num2;
        int min = num1 < num2 ? num1 : num2;
        System.out.println(min);
        System.out.println(max);
        int count = 0;
        for (int i = min; i <= max; i++){
           
            if (i % 3 == 0 && i % 5 == 0){
             count++;
        }
        }
        if(count == 0){
            System.out.println("在" + min + '~' + max + "之间没有满足要求的数字");
        } else {
            System.out.println(count);
        } 
        
    }
}
