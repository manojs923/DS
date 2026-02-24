
import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
          


        // String[] cd=new String[10]; 
        // for(int i=0;i<cd.length;i++){
        //     cd[i]= sc.next();
        // }
        // System.out.println(Arrays.toString(cd));

      int[][]  arr=new int [3][3];
      for(int rows=0;rows<arr.length;rows++){
        for(int cols=0;cols<arr[rows].length;cols++){
            arr[rows][cols]=sc.nextInt();
            sc.close();
            System.out.println(arr[rows][cols]);    
        }
      }


    }
}
