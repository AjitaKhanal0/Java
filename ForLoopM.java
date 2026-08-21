Aimport java.util.Scanner;

public class ForLoopM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        // Repeat menu 7 times
        for (int i = 1; i <= 7; i++) {

            System.out.println("\n........ MENU .........");
            System.out.println("1. Add all numbers");
            System.out.println("2. Multiply all numbers");
            System.out.println("3. Find the largest number");
            System.out.println("4. Find the smallest number");
            System.out.println("5. Increase all numbers by 1");
            System.out.println("6. Display current numbers");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Sum = " + (num1 + num2 + num3));
                    break;

                case 2:
                    System.out.println("Product = " + (num1 * num2 * num3));
                    break;

                case 3:
                    if (num1 >= num2 && num1 >= num3)
                        System.out.println("Largest = " + num1);
                    else if (num2 >= num1 && num2 >= num3)
                        System.out.println("Largest = " + num2);
                    else
                        System.out.println("Largest = " + num3);
                    break;

                case 4:
                    if (num1 <= num2 && num1 <= num3)
                        System.out.println("Smallest = " + num1);
                    else if (num2 <= num1 && num2 <= num3)
                        System.out.println("Smallest = " + num2);
                    else
                        System.out.println("Smallest = " + num3);
                    break;

                case 5:
                    num1++;
                    num2++;
                    num3++;
                    System.out.println("Numbers increased by 1.");
                    System.out.println("Num1 = " + num1);
                    System.out.println("Num2 = " + num2);
                    System.out.println("Num3 = " + num3);
                    break;

                case 6:
                    System.out.println("Current Numbers:");
                    System.out.println("Num1 = " + num1);
                    System.out.println("Num2 = " + num2);
                    System.out.println("Num3 = " + num3);
                    break;

                case 7:
                    System.out.println("Exit selected.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            if (choice == 7) {
                break;
            }
        }
    }
}