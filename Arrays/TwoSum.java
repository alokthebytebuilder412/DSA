/*
 * Brute Force Approach:
 * We check every possible pair using two nested loops.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 *
 * Optimized Approach:
 * We need to find two numbers whose sum equals the target.
 *
 * a + b = target
 * Therefore:
 * a = target - b
 *
 * Instead of checking every possible pair, we can check
 * whether the required complement (target - arr[i])
 * has already been encountered.
 *
 * To achieve this efficiently, we use a HashMap.
 *
 * HashMap stores:
 * Key   -> Array element
 * Value -> Index of that element
 *
 * For every element:
 * 1. Calculate the required complement.
 * 2. Check whether the complement exists in the HashMap.
 * 3. If found, return both indices.
 * 4. Otherwise, store the current element and its index.
 *
 * Time Complexity: O(N) average
 * Space Complexity: O(N)
 */
import java.sql.SQLOutput;
import java.util.*;
public class TwoSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<2){
            System.out.println("Invalid Array size");
            System.exit(-1);
        }
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int tar=sc.nextInt();
        int [] res=twoSum(arr, tar);
        if(res.length==0){
            System.out.println("No pair found");
        }
        else{
            System.out.println("The first id is: "+res[0]);
            System.out.println("The second id is: "+res[1]);
        }
        sc.close();
    }
//    private static int[] BruteForce(int []arr, int tar){
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]+arr[j]==tar){
//                    return new int[]{i,j};
//                }
//            }
//        }
//        return new int[]{};
//    }
    private static int[] twoSum(int []arr, int tar){
        HashMap<Integer,Integer>mp=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            int required=tar-arr[i];
            if(mp.containsKey(required)){
                return new int[]{mp.get(required),i};
            }
            mp.put(arr[i],i);
        }
        return new int[]{};
    }
}
