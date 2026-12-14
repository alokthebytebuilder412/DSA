import java.util.*;
class LargestElement {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        int MaxEle=Integer.MIN_VALUE;
        for(int num:arr){
            MaxEle=Math.max(MaxEle,num);
        }
        System.out.println(MaxEle);
    }
}