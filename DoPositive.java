import java.util.Scanner;
public class DoPositive{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int positivenum=0;
        int negativenum=0;
        int CountPositive=0;
        int CountNegative=0;

        do{

        System.out.println("Enter any number");

        int num=sc.nextInt();

        if(num==0){
            break;
        }
        if(num>0){
            CountPositive++;
            System.out.println("The  sum of positive numner is " +(positivenum+=num));
        }
        else{
            CountNegative++;
           System.out.println( "The sum of negative number is "+(negativenum+=num));
        }

        System.out.println("The sum of total positive number is " +positivenum);
        System.out.println("The sum of total negative number is " + negativenum);
        System.out.println("The count of total positive number is " +CountPositive);
        System.out.println("The count of total negative number is " +CountNegative);
        }
        while(true);
        
        
        
    }
}