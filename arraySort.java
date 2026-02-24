import java.util.Arrays;

public class arraySort {

    public static void main(String[] args) {
        int[] arr={2,2,3,6,5,7};
        
        if(sort(arr)){
            System.out.println( "array is sorted"+Arrays.toString(arr));
        }else{
            System.out.println("not sorted"+Arrays.toString(arr));
        }
        
        
    }

    public static boolean sort(int[] arr){
         for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
         }
         return true;
        
    }
}