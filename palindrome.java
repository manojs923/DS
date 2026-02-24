public class palindrome {
    public static void main(String[] args) {
        String s= "madam";
        if(palindrome(s)){
            System.out.println(s + " is palind");

        }else{
            System.out.println(s+"not palin");
        }
        
    }

    public static boolean palindrome(String s){
         
        int i=0;
        int j=s.length()-1;
        while(i<j)
{
    if(s.charAt(i)!= s.charAt(j)){
        return false;
    }
    i++;
    j--;
}
return true;
    }
    
}
