public class removedplct {
    public static void main(String[] args) {
        int[] arr={2,3,2,4,1,2};
       dplct(arr);

    }
    public static void dplct(int[] arr){
        int n= arr.length;

        int[] result=new  int[n];
    for(int i=0; i<n;i++){

        for(int j=i+1;j<n-1;j++){
            if(arr[i]!=arr[j]){
                result[i]= arr[i];

            }
        }
        
    }for(int num: result ){
        System.out.println(num); 
    }
    }
}

