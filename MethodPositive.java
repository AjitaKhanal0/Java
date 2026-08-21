public class MethodPositive{
    public static boolean ispositive(int num){
        if(num>0){
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args){

    boolean result= ispositive(6);
    System.out.println(" Is the number is positive " + result);
    }
}