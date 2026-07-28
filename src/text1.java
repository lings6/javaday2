import java.util.Scanner;

public class text1 {
    public static void main(String[] args) {
        int arr[] = {33, 5, 22, 44, 55, 33};
        int count = 0;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
            System.out.println(num);
            count++;
            break;}
        }
        if (count == 0){
            System.out.println("没有找到");
        }
    }
}
