import java.util.*;
class PowerFunction {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int pow=sc.nextInt();
        System.out.println(powerfxn(n, pow));
    }
    private static long powerfxn(int n, int pow){
        if(pow==0){
            return 1;
        }
        long ans=powerfxn(n,pow/2);
        if(pow%2==0){
            return  ans*ans;
        }
        else{
            return n*ans*ans;
        }
    }
}