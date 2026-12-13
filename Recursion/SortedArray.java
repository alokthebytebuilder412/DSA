import java.util.*;
class SortedArray{
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr=new int [n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean ans=isSorted(arr, 1);
        System.out.println(ans);
    }
    private static boolean isSorted(int[] arr,int i){
        if(i>=arr.legnth) return true;
        if(arr[i]<arr[i-1]) return false;
        return isSorted(arr,i+1);
    }
}