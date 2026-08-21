public class Ajita{
    private String name;
    private int age;
    private int totalMarks;


    public Ajita(String name, int age, int totalMarks){
        this.name=name;
        this.age=age;
        this.totalMarks=totalMarks;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getTotalMarks(){
        return totalMarks;
    }
    public void setTotalMarks(int totalMarks){
        this.totalMarks=totalMarks;
    }


    public void display(){
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.totalMarks);
    }

}
class Test{

public static void main(String[] args){
        Ajita t=new Ajita("Manoj", 22, 564);
        t.display();
    }
}
