import java.util.ArrayList;
import java.util.Arrays;

public class Main7 {
    public static void main(String[] args) {
    //     ArrayList<ArrayList<Integer>> list= new ArrayList<>();

    //     for(int i=0;i<3;i++){
    //         list.add(new ArrayList<Integer>());
    //     }
    //     list.get(0).add(1);
    //     list.get(0).add(2);
    //      list.get(1).add(56);
    //      list.get(2).add(97);

    //  System.out.println(list);

    int[] arr={1,2,56,89,5};
   reverse(arr);
   System.out.println(Arrays.toString(arr));


    // System.out.println(max(arr));
    // System.out.println(maxrange(arr,1 ,3 ));

    }


    // public static int max(int[] arr){
    //     int maxvalue=arr[0];
    //     for(int i=1;i<arr.length;i++){
    //      if(arr[i]>maxvalue){
    //         maxvalue=arr[i];
    //      }
    //     }
    //     return maxvalue;
    // }

    // public static int maxrange(int[] arr , int start, int end){
    //     int maxrng=arr[start];
    //     for(int i=start;i<end;i++){
    //      if(arr[i]>maxrng){
    //         maxrng=arr[i];
    //      }
    //     }
    //     return maxrng;
    // }

    static void reverse(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            swap(arr,start,end);

            start++;
            end--;
        }
    }
 
    static void swap(int[] arr, int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;

    }
}
