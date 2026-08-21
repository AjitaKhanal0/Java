import java.util.Scanner;
public class Break{
    public static void main(String[] agrs){
        int sum=0;
         Scanner sc=new Scanner(System.in);
        for(int i=1; i<=10; i++){
           
            System.out.println("Enter any number");
            int num1=sc.nextInt();
            if(num1>=0){
                sum+=num1;
                System.out.println("The sum of number is " +sum);
                
            }
            else{
                break;
            }
            }
        }        
    }
