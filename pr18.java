import java.util.Scanner;

public class pr18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int result;
        
        int result1 = n / 2;
        int result2 = 3 * n + 1;
        if (n % 2 == 0 && result1 >=50 ) {  // 偶数
            
            System.out.println("说明：牛妹数");
        } else if (result2 == 1){  // 奇数
           
            System.out.println("说明: 奇数");
        } else{
            System.out.println("偶数");
        }
        
    
    }
}