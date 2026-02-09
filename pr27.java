public class pr27 {
    public static void main(String[] args) {
        int number = 3;
        String name = switch(number){
            case 1 ,2 , 3 , 4, 5->
            "yi";
            
            default ->  "nothing";
           
        };
        System.out.println(name);
    }
}
