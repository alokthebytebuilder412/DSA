/*
NOTE: ASSUME EACH GIVEN ELEMENT IS UNIQUE
Given a rotated sorted array we have to find whether the given target is present in that given array or not
first approach can be the linear search which will give you the complexity of O(N) and space of O(1)
but we have the sorted array (if we forget the rotated part for now) then we can apply binary search here
so if we observe the rotated array there will be always a half sorted portion then we can apply the binary search there
here in this solution we have applied binary search using recursion which will give us the following complexity
- Best case:(O(1)) : first middle-element comparison.
- Average case:(O(log N)) : The search space is reduced by half in each recursive call.
- Worst case: (O(log N))
- Auxiliary space: (O(log N)) : because of the recursive call stack.

Note:
 An iterative implementation of the same algorithm is also possible. Both approaches have O(log N) time complexity,
 but the iterative approach uses O(1) auxiliary space instead of O(log N).
 */
package Recursion;
import java.util.*;
public class RotatedBinarySearch {
    public static void main(String[] args) {
        System.out.println("NOTE:Enter the rotated sorted Array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int tar=sc.nextInt();
        System.out.println(helper(arr,0,n-1,tar));
    }
    private static int helper(int[]arr, int st, int end, int tar){
        // base case
        if(st>end){
            return -1;
        }
        //mid-calculation
        int mid=st+(end-st)/2;
        //answer found at mid
        if(arr[mid]==tar) return mid;
        //left half is sorted
        if(arr[st]<=arr[mid]){
            //answer is present in left half
            if(arr[st]<=tar && arr[mid]>tar){
                return helper(arr,st,mid-1,tar);
            }
            //answer is present in right half
            else{
                return helper(arr,mid+1,end,tar);
            }
        }
        // right half sorted
        else{
            //target is present in right half
            if(arr[mid]<tar && arr[end]>=tar){
                return helper(arr,mid+1,end, tar);
            }
            //target is present in left half
            else{
                return helper(arr,st,mid-1,tar);
            }
        }
    }
}
