import java.util.*;
class RotatedBinarySearch{
    public static void main (String[]args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        System.out.println(search(arr,key,0, arr.length-1));
    }
    private static int search(int []arr, int key, int start, int end){
        if(start>end)return -1;
        int mid=start+(end-start)/2;
        if(arr[mid]==key) return mid;
        if(arr[start]<=arr[mid]){
            if(arr[start]<=key && arr[mid]>key){
                return search(arr, key,start, mid-1);
            }
            else{
                return search(arr, key,mid+1,end);
            }
        }
        else{
            if(arr[mid]<key && arr[end]>=key){
                return search(arr, key,mid+1,end);
            }
            else{
                return search(arr, key,start, mid-1);
            }
        }
    }
}