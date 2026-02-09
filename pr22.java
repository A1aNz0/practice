public class pr22 {
    public static void main(String[] args) {
        double price = 0;
        double usage = 500;
        

        if (usage >= 0 && usage <= 100){
            price = usage * 0.5;
        } else if(usage > 100 && usage <= 200){
            price = 100 * 0.5 + (usage - 100) * 0.8;
        } else if(usage > 200){
            price = 100 * 0.5 + 100 * 0.8 + (usage - 200) * 1.2;      
        }
        System.out.println(price);

    }
}
