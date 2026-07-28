public class text3 {
    public static void main(String[] args) {
       //快慢指针
        int arr[] = {1,1,1,1,2,2,2,2,3,3,3,3};
        int slow = 0;
        int fast = 1;
        while(fast<arr.length){
            if(arr[slow]!=arr[fast]){
                slow++;
                arr[slow]=arr[fast];
            }
            fast++;
        }
        System.out.println(slow+1);
    }
}
