import java.util.Scanner;

public class 数组 {
    public static void main(String[] args) {
        //静态数组
        //动态数组
        int a[]={1,2,3,4,5};
        System.out.println(a[0]);
        int arr[]=new int[5];
        int r[]=new int[100];
        for(int i=0;i<5;i++){
            arr[i]=i;
            System.out.println(arr[i]);
        }
        //键盘录入
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
    }

}
