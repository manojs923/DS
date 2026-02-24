import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int inpt= sc.nextInt();

        switch(inpt){
            case 1:
                System.out.println("insert");
                break; 
                case 2:
                    System.out.println("update");
                    break;
                    default:
                        System.out.println("wrong");
        }

    }
    
}
