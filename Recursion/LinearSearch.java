import java.util.*;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int key=sc.nextInt();
        int ans =search(arr,key,0);
        System.out.println(ans);

    }
    private static int search(int []arr, int key, int i){
        if(i==arr.length) return -1;
        if(arr[i]==key) return i;
        return search(arr, key, i+1);
    }
}