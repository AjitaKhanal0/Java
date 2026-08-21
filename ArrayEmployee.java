import java.util.Scanner;
import java.util.Arrays;

public class ArrayEmployee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the number of employees
        System.out.print("Enter the number of employees: ");
        int num = sc.nextInt();
        sc.nextLine(); 
        
        String[] employee = new String[num];

        
        for (int i = 0; i < employee.length; i++) {
            System.out.print("Enter employee name " + (i + 1) + ": ");
            employee[i] = sc.nextLine();
        }

     
        System.out.println("Employee List: " + Arrays.toString(employee));

    
        System.out.print("Enter the employee name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        // Search for the name
        for (int i = 0; i < employee.length; i++) {

            if (employee[i].equalsIgnoreCase(search)) {

                found = true;

                System.out.println("Employee found at index: " + i);

                // ask for new name
                System.out.print("Enter the new employee name: ");
                String newName = sc.nextLine();

                // replace the old name
                employee[i] = newName;

                // display updated array
                System.out.println("Updated Employee List: " + Arrays.toString(employee));

                break;
            }
        }

        // If not found
        if (!found) {
            System.out.println("Employee name not found.");
        }

        sc.close();
    }
}