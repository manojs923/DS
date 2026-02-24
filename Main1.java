import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);



    //   String name="dvbfv";
    //   if(name.length()>5){
    //     System.out.println("array index out of bound");
    //   }else{
    //   System.out.println(name.charAt(7));
    //   }

    // char ch= sc.next().charAt(0);
    //   if(ch>='a' && ch<='z'){
    //     System.out.println("lower case");
    //   }else{
    //     System.out.println("upper case");
    //   }


    // int n= sc.nextInt();
    // int a=0;
    // int b= 1;
    // int count=2;

    // while(count<=n){
    //     int temp= b;
    //     b= a+b;
    //     a=temp;
    //     count++;


    // }
    // System.out.println(b);


    // int n=775634778;

    // int count=0;
    // int ans=0;
    // while(n>0){
    //     int res= n%10;
    //     if(res == 7){
    //         count++;
            
    //     }
    //     ans=ans*10+res;
    //     n=n/10;

    // }
    // System.out.println(count);
    // System.out.println(ans);


    //Given an integer number n, return the difference between the product of its digits and the sum of its digits.

//     int n=234;
//     int prdct= 1;
//     int sum=0;
// int result=0;

//     while(n>0){
//         int lastdgt = n % 10;
//         prdct = prdct * lastdgt;

//         sum = sum + lastdgt;
//            n = n / 10;
//     }
 
//     result= prdct - sum;
//     System.out.println(result);
//    

//Input a number and print all the factors of that number (use loops).
// int num= sc.nextInt();

// int i=1;
// System.out.println("factors of "+num+" are:");
// while(i<=num){
    
//     if(num%i==0){
//         System.out.println(i+"");
//     }
//     i++;

// input a value from user , until user press 0 and sum all the values
// int sum=0;
// System.out.println("enter the value to sum, press 0 to stop");
// while(true){
//     int value=sc.nextInt();
//     if(value==0){
//         break;
//     }
//     sum=sum+value;
// }
// System.out.println("the sum of the values is: "+sum);

// Take integer inputs till the user enters 0 and print the largest number from all.

// int largest= Integer.MIN_VALUE;
// int num;

// while(true){
//  num=sc.nextInt();
//  if(num==0){
//     break;
//  }
//  if(num>largest){
//     largest=num;
//  }
// }
// if(largest==Integer.MIN_VALUE){
//     System.out.println("no number entered");
// }else{
//     System.out.println("the largest number is: "+largest);  



// }


// int count =0;
// for(int day=1; day<=31;day++){
//     if(day%2==0){
//         count++;
//     }
    
// }
// System.out.println(count);

// Write a program to print the sum of negative numbers, sum of positive even 
// numbers and the sum of positive odd numbers from a list of numbers (N) entered by the user. 
// The list terminates when the user enters a zero.

int sumnegtive=0;
int sumpstveven=0;
int sumpstvodd=0;
while(true){
    int num=sc.nextInt();
    if(num==0){
        break;
    }else if(num<0){
        sumnegtive= sumnegtive+num;
    }else if(num%2==0){
        sumpstveven= sumpstveven+num;
    }else{
        sumpstvodd= sumpstvodd+num;
    }
}
System.out.println("the sum of negative numbers is: "+sumnegtive);
System.out.println("the sum of positive even numbers is: "+sumpstveven);
System.out.println("the sum of positive odd numbers is: "+sumpstvodd);
    }
}

    



