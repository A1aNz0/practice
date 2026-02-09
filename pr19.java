public class pr19 {
    public static void main(String[] args) {
        double price = 1000;
        if (price > 0){
            if( price < 10){
            System.out.println("No sale");
        } else if (price > 10 && price < 50){
            price = price - 8;
             System.out.println(price);
        } else if (price > 50 && price < 100){
            price = price - 30;
             System.out.println(price);
        } else if (price > 100 && price < 200){
            price = price - 50;
             System.out.println(price);
        } else{
            price = price - 90;
             System.out.println(price);
        }
       
    }
    }
}
