import java.util.Scanner;

public class Week {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any day");
        String days = sc.nextLine();

        switch (days) {
            case "Sunday":
                // case"Ajita":
                // case"khanal":
                System.out.println("Wake up early.");
                break;

            case "Monday":
                System.out.println("Exercise for 30 minutes.");
                break;

            case "Tuesday":
                System.out.println("Study for 2 hours.");
                break;

            case "Wednesday":
                System.out.println("Practice coding for 1 hour.");
                break;

            case "Thursday":
                System.out.println("Read a book for 30 minutes.");
                break;

            case "Friday":
                System.out.println("Help your family with household work.");
                break;

            case "Saturday":
                System.out.println("Revise everything you learned during the week.");
                break;

            default:
                System.out.println("Invalid day");
                break;
        }

    
    }
}