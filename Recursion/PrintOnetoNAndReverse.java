import java.util.*;
public class PrintOnetoNAndReverse{
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        Ascending(5);
        System.out.println();
        Descending(5);
    }
    private static void Ascending(int n){
        if(n==0) return;
        Ascending(n-1);
        System.out.print(n+" ");
    }
    private static void Descending(int n){
        if(n==0) return;
        System.out.print(n);
        Descending(n-1);
    }
}