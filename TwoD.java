import java.util.Scanner;

public class TwoD {
    public static void main(String[] args) {
        int[][] arr = new int[3][3];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter the value: ");
                arr[i][j] = sc.nextInt();
                
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length;  j++) {
                
                System.out.println(arr[i][j] + " ");

            }
            System.out.println();
        }

 
    }

}


