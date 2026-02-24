import java.util.Arrays;

public class MaximumSubArray {
    public static void main(String[] args) {
        int[] arr={1,-2,-3,4,5,-1};
       System.out.println(subarray(arr));
    }
    public static int subarray(int[] arr){
    int n= arr.length;
        int max=Integer.MIN_VALUE;
        int sum=0;
for(int i=0;i<n;i++){
    sum+=arr[i];

    if(sum>max){
        max=sum;
    }
    if(sum<0){
        sum=0;
    }
}
return max;
    }
}
