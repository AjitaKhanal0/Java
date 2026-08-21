import java.util.Scanner;
public class StringCheck{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any sentence.");
        String sentence=sc.nextLine();
        
        System.out.println("orginal string is " +sentence);

        System.out.println("The total number of character is "+(sentence.length()));

        System.out.println("The String in uppercase is "+(sentence.toUpperCase()));

        System.out.println("The string in lowercase is "+(sentence.toLowerCase()));

        System.out.println("The first character is "+(sentence.charAt(0)));

        System.out.println("The last character is "+(sentence.charAt(sentence.length() - 1)));

        System.out.println("The string contians 'java' " +(sentence.contains("java")));

        System.out.println("Remove leading and trailing spaces is "+(sentence.trim())+"'");

    

    }
} 