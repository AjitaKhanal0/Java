public class ConvertYrs{
    public static void main(String[] args){
        int days=986;
        double years= days/365;
        int remdays=days%365;
        double months=remdays/30;
        double Days=remdays%30;

    System.out.println("the years is " +years);
    System.out.println("the months is " +months);
    System.out.println("the days is " +Days);


    }
}