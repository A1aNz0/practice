import java.util.Scanner;

public class pr32 {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please choice a number");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= n; i++){
            System.out.println(i);
            if(i % 2 == 0){
            sum = sum - i;
        }else{ 
            sum = sum + i;
        }
        }
        System.out.println(sum);
        
    }
}
