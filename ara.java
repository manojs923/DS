public class ara {
    public static void main(String[] args) {
       
        int[] arr = { 1, 2, 5, 8, 9 };
        hightnum(arr);
    }

    public static void hightnum(int[] arr) {
        int largest = 0;
        int secndhgt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secndhgt=largest;
                largest = arr[i];
            }else 
            if (arr[i] < largest && arr[i] > secndhgt) {
                secndhgt = arr[i];

            }

        }

        System.out.println("second largest: "+secndhgt);

    }
}
