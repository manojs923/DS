public class Main10 {
    public static void main(String[] args) {
        Main10 in=new Main10();
      
           in.func(121);
    }
    
    public static void func(int n ){

        int original=n;
        int rev=0;

        while(n>0){
        int res= n%10;
        n=n/10;
        rev= rev*10+ res; 
    }

    if(rev== original){
        System.out.println("it si a palindrome ");
    }else {
        System.out.println("not a palindrome");
    }
    }
}
