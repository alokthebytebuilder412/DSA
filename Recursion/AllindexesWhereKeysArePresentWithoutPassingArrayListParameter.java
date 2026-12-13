import java.util.*;
class AllindexesWhereKeysArePresentWithoutPassingArrayListParameter{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        System.out.print(search(arr,key,0));
    }
    private static ArrayList<Integer> search(int[] arr,int key,int i){
        ArrayList<Integer> ans=new ArrayList<>();
        if(i==arr.length) return ans;
        if(key==arr[i]){
            ans.add(key);
        }
        ans.addAll(search(arr,key,i+1));
        return ans;
    }
}