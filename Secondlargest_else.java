public class Secondlargest_else {
    public static void main(String[] args) {
        int [] arr={2,4,3,6,5,8,7,9};
        secondlargest(arr);

    }
    public static void  secondlargest(int[] arr){
    
      int largest=0;
      int secondlargest=0;
      for(int num:arr){
        if(num>largest){
            secondlargest=largest;
            largest = num;

        }else if( num >secondlargest && num!=largest ){
            secondlargest=num;
        }

      }
      if(secondlargest==0){
        System.out.println("No second largest"+secondlargest);
      }else{
        System.out.println("the seconlargest is:"+ secondlargest);
      }
    }
}
