public class CalOverloading{

    public void add(){
        System.out.println("Add");
    }

    public int add(int a, int b){

        return a+b;
    }

    public int add(int a, int b, int c){
    
    return a-c+b;
    }

    public static void main(String[] args){
        CalOverloading c=new CalOverloading();

        int result=c.add(5,6);
        int results=c.add(6,8,9);

        c.add();

        System.out.println(result);
        System.out.println(results);
    }





}