import java.util.*;
public class CountDigits{
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(digCount(n));
    }
    private static int digCount(int n){
        if(n<10)return 1;
        return 1+digCount(n/10);
    }
}