import java.util.*;
class AllindexesWhereKeysArePresent{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        ArrayList<Integer> ans=new ArrayList<>();
        System.out.println(helper(arr,ans, key, 0));
    }
    private static ArrayList<Integer> helper(int[] arr,ArrayList<Integer> ans,int key,int i){
        if(i==arr.length) return ans;
        if(key==arr[i]){
            ans.add(i);
        }
        return helper(arr,ans, key, i+1);
    }
}