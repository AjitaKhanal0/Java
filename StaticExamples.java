public class StaticExamples{


//     static String name= "ram";
//     static int age=6;
//     static  String address="butwal";

    static String name;
    static int age;
    static  String address;


    public static void display(){
      System.out.println(age);
    }
    public static void main(String[] args){
      name = "Ajita";
      age =98;
      address="butwal";


      System.out.println(name);
      display();
      System.out.println(address);




    }
}