public class Main3 {
    public static void main(String[] args) {
      String greet="hello greet";
      print(greet);     
 System.out.println(sum(5,8));

 
swap(5,6 );
    }
 
    static void print(String greet){
        System.out.println(greet);
        
    }
    static int sum(int a , int b){

        return a+b;
    
    }

    static int swap(int a , int b){
        int temp= a;
        a=b;
        b=temp;
        return a;
    }
}
