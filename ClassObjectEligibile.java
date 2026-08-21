public class ClassObjectEligibile{
    private String name;
    private int age;


    private String CheckEligible(){
        if(age>=18){
            return name +" is eligible to vote";

        }
        else{
            return name +" is not eligible to vote";
        }
    }

    public static void main(String[] args){
        ClassObjectEligibile c=new ClassObjectEligibile();
        ClassObjectEligibile o=new ClassObjectEligibile();

        c.name="Ajita Khanal";
        c.age=21;

        o.name = "Manoj Gyanwali";
        o.age =13;

        String check=c.CheckEligible();
        String eligible=o.CheckEligible();

        System.out.println(check);
        System.out.println(eligible);
    }
}