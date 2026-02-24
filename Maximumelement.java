public class Maximumelement {
    public static void main(String[] args) {
        int[] arr={2,5,4,5,6};
        maximum(arr);
      System.out.println(maximum(arr));
    }

    public static int maximum(int[] arr){

        int max=0;
        for(int i= 0 ;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
           
        }
         return max;

    }
}
