public class Rectangle{
    private int length;
    private int breadth;


    private int area(){
        int area=length*breadth;

        return area;
    }
    public static void main(String[] args){
        Rectangle r=new Rectangle();
        r.length=5;
        r.breadth=5;
        int totalarea =r.area();
         System.out.println(totalarea);

        Rectangle r1=new Rectangle();
        r1.length=2;
        r1.breadth=2;

        int tarea=r1.area();
        System.out.println(tarea);
        
    

    }

}