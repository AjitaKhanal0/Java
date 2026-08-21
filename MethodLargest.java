public class MethodLargest{

    public static  int largest(int num1, int num2){
        if(num1>num2){
            return num1;
        }
        else{
            return num2;
        }

    }

    public static void main(String[] args){
        int result=largest(6,9);
        System.out.println("The largest number is "+result);
    }
}
