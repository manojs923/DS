public class Sortedornot {
    public static void main(String[] args) {
       int[] arr={2,3,4,5,6,5};
       boolean sorted= true;
       for(int i=0;i<arr.length-1;i++){
        if(arr[i]>arr[i+1]){
           
            sorted= false;

        }
       }
       if(sorted){
        System.out.println("true");
       } else{
        System.out.println("false");
       }
    }
}
