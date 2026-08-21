import java.util.Scanner;
public class SimpleInterest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a principal");
        double principle=sc.nextDouble();

        System.out.println("Enter a time");
        int time=sc.nextInt();

        System.out.println("Enter a rate");
        double rate=sc.nextDouble();

        double SI=(principle*time*rate)/100;
        System.out.println("The simple interest is " +SI);

    }
}