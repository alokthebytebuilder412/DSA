import java.util.*;
class Fibonacci{
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(fib(n));
    }
    private static int fib(int n){
        if(n<=1) return n;
        return fib(n-1)+fib(n-2);
    }
}