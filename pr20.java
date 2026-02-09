public class pr20 {
    public static void main (String [] arg){
        double CardMoney = 0;
        double price = 10000;
        if (price < 1000){
            CardMoney = price + CardMoney;
        }  else if (price >= 1000 && price < 2000){
            CardMoney = price  + 200 + CardMoney;
        }  else if (price >= 2000 && price < 3000){
            CardMoney = price + 500 + CardMoney;
        }  else if (price >= 3000 && price < 5000){
            CardMoney = price + 700 + CardMoney;
        }  else if (price >= 5000 && price < 10000){
            CardMoney = price + 1300 + CardMoney;
        }   else if (price >= 10000 && price < 20000){
            CardMoney = price + 2500 + CardMoney;
        }   else if (price >= 20000 && price < 50000){
            CardMoney = price + 6000 + CardMoney;
        }   else if (price >= 50000){
            CardMoney = price + 15000 + CardMoney;
        }
        System.out.println(CardMoney);
    }
}
