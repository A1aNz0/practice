import java.util.Scanner;

public class pr17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入饿了么原价：");
        double elemeOriginal = sc.nextDouble();
        double sale = elemeOriginal * 0.9;
        System.out.println("饿了么9折后价格: " + sale);
        System.out.println(sale);
        System.out.print("请输入美团原价：");
        double meituanOriginal = sc.nextDouble();
        double meituan = meituanOriginal;
        if (meituan >= 30){
            meituan = meituan - 10;
        }

       if(meituan < sale){
        System.out.println("美团优惠更大,价格是: " + meituan);
       } else if (meituan > sale) {
        System.out.println("饿了么优惠更大,价格是: " + sale);
       } else{
        System.out.println("两家优惠相同,都为: " + meituan);
       }
    }
}
