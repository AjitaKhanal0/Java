public class ConRectangle{
    private int length;
    private int breadth;

    public ConRectangle(int length, int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    public int getLength(){
        return length;
    }
    public int getBreadth(){
        return breadth;
    }

    private void display(){
        System.out.println(this.length);
        System.out.println(this.breadth);

        
    }

        public static void main(String[] args){
            ConRectangle r=new ConRectangle(20,5);

            System.out.println(r.length*r.breadth);
           
            r.display();
        
    }
}