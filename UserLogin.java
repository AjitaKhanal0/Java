import java.util.Scanner;
public class UserLogin{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String correctusername="admin";
        String correctpassword="java123";

        System.out.println("Enter your username");
        String username=sc.nextLine();

        System.out.println("Enter a password");
        String password=sc.nextLine();

        System.out.println(username.trim());
        System.out.println(password.trim());

        boolean isusercorrect=username.equalsIgnoreCase(correctusername);
        boolean ispasscorrect=password.equals(correctpassword);

        if(isusercorrect && ispasscorrect){
            System.out.println("Login Successfull");
        }
        else if(!isusercorrect && !ispasscorrect){
            System.out.println("Inavalid username and passsword");
        }
        else if(!isusercorrect){
            System.out.println("Invalid username");
        }
        else{
            System.out.println("Invalid Password");
        }
    }
}