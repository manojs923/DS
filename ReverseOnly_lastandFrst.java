import java.util.Arrays;

public class ReverseOnly_lastandFrst {
    public static void main(String[] args) {
        
        int[] arr={1,2,3,4,5,6,7,8,9,0};
        rvrs(arr);

    }
    public static void rvrs(int[] arr){
        int i=0;
        int j= arr.length-1;

        int temp=arr[i];
        arr[i]= arr[j];
        arr[j]=temp;
      
            System.out.println(Arrays.toString(arr));
        
    }
    
}
