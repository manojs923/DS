import java.util.Arrays;

public class MoveZeroEnd {
    public static void main(String[] args) {
        int[] arr={1,0,2,0,1};
        zeroEnd(arr);

    }
    public static void zeroEnd(int[] arr){
        int i=0;
        int j= arr.length-1;
        if(arr[i]!=0){
            i++;
        }
        int temp=arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
        System.out.println(Arrays.toString(arr));
    }
}
