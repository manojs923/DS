import java.util.Scanner;

public class Main4 {

    static int x=  90;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        System.out.println(x);
        int x=30;
        System.out.println(x);
        tr();
       
        int n=sc.nextInt();
        if(isPrime(n)){
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
        
    }
    static void tr(){
        System.out.println(x);
    }

    static boolean isPrime(int n){
        if(n<1){
            return false;
        }

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
