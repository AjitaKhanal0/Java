public class ClassObjectStudent{
    private int rollNo;
    private String name;
    private int marks;

    private int details(){
        return rollNo;
        }
        private String detailss(){
        
            return name;
        }
        private int detailsss(){
            return marks;
        }
    

    public static void main(String[] args){
        ClassObjectStudent c=new ClassObjectStudent();

        c.rollNo=2;
        c.name="Manoj Gyanwali";
        c.marks=85;


        int Students=c.details();
        String nameee=c.detailss();
        int markk=c.detailsss();
         System.out.println(nameee);

        System.out.println(Students);
        System.out.println(markk);
       
    }

    
}