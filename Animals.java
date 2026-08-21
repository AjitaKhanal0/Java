
public class Animals{
    String petname="tommy";
    int age=4;
    String color="gray";
    public void makeSound(){
        System.out.println("Make sound");
    }
    public void sleep(){
        System.out.println("Animals is sleeping");
    }
    

    


    public static void main(String[] args){
        Animals a=new Animals();
        a.makeSound();
        a.sleep();
        
    }
}