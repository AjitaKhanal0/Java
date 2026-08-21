
import java.util.Arrays;
public class ReverseArray{
    public static void main(String[] arg){
        int[] arr= {5,4,3,2,1};

        // System.out.println("reverse the array");
         int left=0;
         int right=arr.length-1;
         int temp;
        

            if(left<right){
                temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
            
            System.out.println("Reversed array: " + Arrays.toString(arr));
        
        

        

        
        
        
    


    }
}