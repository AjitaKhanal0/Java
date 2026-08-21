public class GetSet{
    private int age;

    public GetSet(int age){
        this.age=age;
    }

    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
    public void display(){
        System.out.println(this.age);
    }
    

    }



class Test{

    public static void main(String[] args){
        GetSet s = new GetSet(5);

        s.display();


    }
}