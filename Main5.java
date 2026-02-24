import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        int low=sc.nextInt();
        int high=sc.nextInt();
       System.out.println("the prime no between "+low+" and "+high+" are:");
         range(low,high);

        // System.out.println(frstntr(n));
        sc.close();
    }

    // static int frstntr(int n){
    //     return n*(n+1)/2;
    // }
    
    static boolean isprime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2; i<=Math.sqrt(num);i++){
            if(num%i==0){
             return false;
            } 
            
        }return true;
       
    }

    static void range(int low, int high){
        for(int i=low;i<=high;i++){
            if(isprime(i)){
                System.out.println(i);
            }
        }
    }    
}
