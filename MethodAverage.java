public class MethodAverage{
    public static float average(float num, float num1, float num2){
        return (num+num1+num2)/3.0f;
        
    }
    public static void main(String[] args){
        float result=average(6.0f,4.0f,3.0f);
        System.out.println("The average of 3 number is " +result);
    }
}

