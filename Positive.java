import java.util.Scanner;
public class Positive{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int sum=0;
        for(int i=1; i<=10; i++){
          System.out.println("Enter any number");
          int num=sc.nextInt();

           if(num<0){
            System.out.println("Ignoring negative numbers : "+ num);
            continue;
           } 

            System.out.println(" Adding positive numbers ");
            sum+=num;
            System.out.println(sum);
            

          }
     
        }



    }

