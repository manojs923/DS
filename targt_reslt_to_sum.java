public class targt_reslt_to_sum {
    public static void main(String[] args) {
        int arr[]={2,4,5,3,6};
        int target= 9;
        
       int[] result=rslt(arr, target);

       if(result != null){
        System.out.println("indices"+ result[0] + " , "+ result[1]);
       }else{
        System.out.println("no indices");
       }
    }

    public static int[] rslt(int arr[], int target){

        int left=0;
        int right= arr.length-1;

        while(left<right){
            int sum = arr[left]+arr[right];
            
            if(sum == target){
                return new int[]{left,right}; 
            } else if(sum<target){
                left++;
                
            }else {
                right--;
            }
        
        

        }return null;
}}
