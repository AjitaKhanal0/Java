import java.util.Scanner;
public class Student{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
      
            System.out.println("Enter first number");
            int num=sc.nextInt();
            System.out.println("Enter second number");
            int num2=sc.nextInt();
            System.out.println("Enter  third number");
            int num3=sc.nextInt();

              for(int i=0; i<7; i++){
                System.out.println("\n......Menu.......");
                System.out.println("1.Add all number");
                System.out.println("2. Subtract all number");
                System.out.println("3. Multiply all  number");
                System.out.println("4. Largest number");
                System.out.println("5. Smallest number");
                System.out.println("6. Increase all number by one");
                System.out.println("7. Display  current number");
                System.out.println("8. exit");

                System.out.println("Enter any choice number");
                int choice=sc.nextInt();

                switch(choice){
                    case'1':
                    System.out.println( "The sum of three number is "+(num+num2+num3));
                    break;

                    case'2':
                    System.out.println("The sub of three number is "+(num-num2-num3));
                    break;

                    case'3':
                    System.out.println("The multiply of three number is " +(num*num2*num3));
                    break;

                    case'4':

                    if(num>num2 && num>num3){
                        System.out.println("num is largest number");
                    }
                    else if(num2>num && num2>num3){
                        System.out.println("num2 is largest number");
                    }
                    else{
                        System.out.println("num3 is largest number");
                    }
                    break;

                    case'5':

                    if(num<num2 && num<num3){
                        System.out.println("num is samllest number");
                    }
                    else if(num2<num && num2<num3){
                        System.out.println("num2 is smallest number");
                    }
                    else{
                        System.out.println("num3 is smallest number");
                    }
                    break;

                    case'6':
                    num++;
                    num2++;
                    num3++;
                    System.out.println("increase num by one "+num);
                    System.out.println("increase num by one "+num2);
                    System.out.println("increase num by one "+num3);
                    break;

                    case'7':
                    System.out.println("Current number.");
                    System.out.println(num);
                    System.out.println(num2);
                    System.out.println(num3);
                    break;
                    
                    case'8':
                    System.out.println("selected exit");
                    break;

                    default:
                        System.out.println("Invalid choice");
                        break;
                    

                }
              }
    }
}