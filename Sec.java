public class Sec {
    public static void main(String[] args) {
        int second = 3661;
        int hour = second / 3600;
        System.out.println(hour);


        int min = second % 3600 / 60;
        System.out.println(min);


        int seconds = second % 3600 % 60;
        System.out.println(seconds);
    }
}
