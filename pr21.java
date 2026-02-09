import java.util.Scanner;

public class pr21 {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your weight: ");
        double weight = sc.nextDouble();
        System.out.println("Please Enter your height: ");
        double height = sc.nextDouble();
        double bmi = weight / (height * height);

        if (bmi <18.5){
            System.out.println("消瘦");
        } else if (bmi >= 18.5 && bmi <= 23.9){
            System.out.println("正常");
        }  else if (bmi >= 24.0 && bmi <= 26.9){
            System.out.println("偏胖");
        }   else if (bmi >= 27.0 && bmi <= 29.9){
            System.out.println("肥胖");
        }   else if (bmi >= 30){
            System.out.println("严重肥胖");
        }
    }
}
