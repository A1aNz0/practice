public class pr13 {
    public static void main(String[] args) {
        int number = 17;
        int ge =  number % 10;
        int shi = number / 10;

        boolean result = ge == 7 || shi == 7 || number % 7 == 0;
        System.out.println(result);
    }
}
