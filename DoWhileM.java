import java.util.Scanner;

public class DoWhileM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("....Menu....");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter a choice number: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter the first number: ");
                    int num = sc.nextInt();
                    System.out.print("Enter the second number: ");
                    int num2 = sc.nextInt();
                    System.out.println("The sum of two numbers is: " + (num + num2));
                    break;
                }
                case 2: {
                    System.out.print("Enter the first number: ");
                    int num = sc.nextInt();
                    System.out.print("Enter the second number: ");
                    int num2 = sc.nextInt();
                    System.out.println("The subtraction of two numbers is: " + (num - num2));
                    break;
                }
                case 3: {
                    System.out.print("Enter the first number: ");
                    int num = sc.nextInt();
                    System.out.print("Enter the second number: ");
                    int num2 = sc.nextInt();
                    System.out.println("The multiplication of two numbers is: " + (num * num2));
                    break;
                }
                case 4: {
                    System.out.print("Enter the first number: ");
                    int num = sc.nextInt();
                    System.out.print("Enter the second number: ");
                    int num2 = sc.nextInt();
                    if (num2 != 0) {
                        System.out.println("The division of two numbers is: " + ((double) num / num2));
                    } else {
                        System.out.println("Cannot divide by zero.");
                    }
                    break;
                }
                case 5:
                    System.out.println("Program terminated.");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }

        } while (choice != 5);

        
    }
}
