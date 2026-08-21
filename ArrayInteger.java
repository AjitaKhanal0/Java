import java.util.Scanner;
import java.util.Arrays;

public class ArrayInteger {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("How many integers do you want to enter? ");
        int num = sc.nextInt();

        
        int[] number = new int[num];

        for (int i = 0; i < number.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            number[i] = sc.nextInt();
        }

     
        System.out.println("Array: " + Arrays.toString(number));

        // Counters
        int evenCount = 0;
        int oddCount = 0;
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
        int totalSum = 0;

    
        for (int i = 0; i < number.length; i++) {

            // Sum
            totalSum += number[i];

            // Even or Odd
            if (number[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

          //P/N/Z
            if (number[i] > 0) {
                positiveCount++;
            } else if (number[i] < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
        }

     
        System.out.println("Number of even numbers: " + evenCount);
        System.out.println("Number of odd numbers: " + oddCount);
        System.out.println("Number of positive numbers: " + positiveCount);
        System.out.println("Number of negative numbers: " + negativeCount);
        System.out.println("Number of zeros: " + zeroCount);
        System.out.println("Sum of all numbers: " + totalSum);

    
    }
}