public class FirstClass{
    private int x=48;
    private int y=20;

    private void display(){
        System.out.println("x is "+x);
        System.out.println("y is "+y);

    }

    public static void main(String[] args){
        FirstClass f1=new FirstClass();
        f1.display();
    }
    
}