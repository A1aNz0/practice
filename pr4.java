import java.util.Scanner;

public class pr4 {
    public static void main(String[] args) {
         item xueping = new item();
         xueping.price = 50;
        item caoxie = new item();
        caoxie.price = 300;
        item changjian = new item();
        changjian.price = 350;
        Scanner sc = new Scanner(System.in);
        String ac = sc.next();
        System.out.println(ac);
    }
    
}


class item {
    int price;
}

