import java.util.Scanner;
public class MonthSwitch{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter any months");
        String months = sc.nextLine();

        switch(months){
            case"January":
            case "February":
            case"March":
            System.out.println("first three months");
            break;

            case "April":
            case "May":
            case "June":
            System.out.println("Second qurtile");
            break;

            case "July":
            case "August":
            case "September":
            System.out.println("Third Quartile");
            break;


            case "October":
            case "November":
            case "December":       
            System.out.println("Fourth Quartile ") ;
            break;

            default:
                System.out.println("Invalid months");
                break;

        }
    }
}