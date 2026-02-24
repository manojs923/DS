import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;

public class sortedarray {
    public static void main(String[] args) {
        int arr[] = {3, 6 ,5 ,4, 8 };
        Arrays.sort(arr);        
    }
    public static void decending(int[] arr){
        for(int i=0;i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i]=temp;
        }
    }
}
