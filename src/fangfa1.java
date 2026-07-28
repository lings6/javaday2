import java.util.Scanner;

public class fangfa1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int sum=0;
        for (int i = 0; i < arr.length; ) {
            int num = sc.nextInt();
            if (num >= 0 && num <= 100) {
                arr[i] = num;
                i++;
            } else System.out.println("输入的数字不在0-100之间");
        }
        for (int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        int rsum=0;
        int max,min;
        max=getMax(arr);
        min=getMin(arr);
        rsum=sum-max-min;
        System.out.println(rsum/3);
    }

    public static int getMax(int arr[]) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static int getMin(int arr[]){
       int min=arr[0] ;
       for (int i=1;i<arr.length;i++){
           if (arr[i]<min){
               min=arr[i];
           }
       }
       return min;
    }
}
