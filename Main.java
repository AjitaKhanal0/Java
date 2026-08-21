
    class Triangle implements Shape{
        @Override
        public void draw(){
            System.out.println("This is triangle");
        }
    }

    class Square implements Shape{
        @Override
        public void draw(){
            System.out.println("This is square");
        }
    }
    public class Main{

     public static void main(String[] args){
        Shape s= new Triangle();
        Shape s1 = new Square();
        s.draw();
        s1.draw();
     }



    }
