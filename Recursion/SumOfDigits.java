import java.util.*;
public class SumOfDigits {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(digitSum(n));
    }
    private static int digitSum(int n){
        if(n==0)return 0;
        return n%10+digitSum(n/10);
    }
}