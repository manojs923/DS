public class Main11 {
    public static void main(String[] args) {
        Main11 in=new Main11();
        int value=153566;
        int digist=  String.valueOf(value).length();
        armstr(value, digist);
    }


    public static void armstr(int  n, int digits ){
        int dbl=digits;
        int value=n;
        int rem=0;
        while(n>0){
            int rndr= n%10;
            rem += Math.pow(rndr , dbl);
            n=n/10;
        }

        if(rem==value){
            System.out.println("it is an armstrong number");
        }
        else{
            System.out.println("not an armstrong number");
        }

    }
}
