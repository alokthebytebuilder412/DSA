import java.util.*;
class  sumOfFirstNnumbers{
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(FindSum(n));
    }
    private static int FindSum(int n){
        if(n==0) return 0;
        return n+FindSum(n-1);
    }
}