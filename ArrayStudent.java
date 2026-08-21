import java.util.Scanner;
public class ArrayStudent{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter  number of student");
        int stuN=sc.nextInt();

        int[] marks=new int[stuN];
        for(int i=0; i<stuN; i++){
            System.out.println("Enter the marks of student" );
            marks[i]=sc.nextInt();
        }
            int totalmarks=0;
            for(int i=0; i<marks.length; i++){
                 totalmarks = totalmarks+marks[i];
            }
            int average= totalmarks/marks.length;
            System.out.println("The total marks of subject: "+ totalmarks);
            System.out.println("The average of total marks is " +average);


            int highest=marks[0];
            int smallest=marks[0];
            for(int i=0;i<marks.length;i++){
                if(marks[i]>highest){
                    highest=marks[i];
                }
                if(marks[i]<smallest){
                    smallest=marks[i];
                }
            }
            System.out.println("The highest marks of students is "+highest);
            System.out.println("The smallest marks of students is "+smallest);





        
            

            





      
            
            // System.out.println(totalMarks);
         

        

    }
}
