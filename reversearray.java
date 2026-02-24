import java.util.Arrays;

public class reversearray {
    public static void main(String[] args) {
        int[] arr= {2,3,5,4,60};
        
        reverse(arr);
    }

    public static void reverse(int[] arr){
        int  n=arr.length;
        int i= 0;
        int j=n-1;
        while(i<j){
            int temp= arr[i];
            arr[i]= arr[j];
            arr[j]= temp; 
            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
