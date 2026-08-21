import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a first number");
        System.out.println("Enter a second number ");
        double num1=sc.nextDouble();
        double num2=sc.nextDouble();
        System.out.println("Enter any operator (+, -, *, /)");
        char operator=sc.next().charAt(0);
         
   


      //   switch(operator){
      //       case'+':
      //       System.out.println("The sum of number is " +(num1+num2));
      //       break;

      //       case'-':
      //       System.out.println("The sub of number is " +(num1-num2));
      //       break;

      //       case '*':
      //           System.out.println("The mul of number is " +(num1*num2));
      //           break;

      //           case'/':
      //           System.out.println("the div of number is " +(num1/num2));
      //           break;

      //           default:
      //               System.out.println("Invalid number");
      //               break;
      //   }
        


         if(operator=='+'){
            System.out.println("The sum num1 and num2 is " +(num1+num2));
         }
         else if(operator=='-'){
            System.out.println("The sub of num1 and num2 is " +(num1-num2));
         }
         else if(operator=='*'){
            System.out.println("The mul of num1 and num2 is " +(num1*num2));
         }
         else if(operator=='/'){
            System.out.println("The div of num1 and num2 is " +(num1/num2));
         }
         else{
            System.out.println("Invalid  operators");
         }



       


       



    }
}
        

































//         int a=9;
//         int b=5;
        




//         switch(){
//             case'+':
//             System.out.println(a+b);
//             break;
            
//             case'-':
//             System.out.println(a-b);
//             break;

//             case'*':
//             System.out.println(a-)
//         }
//     }
// }