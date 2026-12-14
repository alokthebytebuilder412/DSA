import java.util.*;
class isPalindrome{
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(checkPalindrome(str, 0, str.length()-1));
    }
    // If there is no special characters
    /**
    private static boolean checkPalindrome(String str, int i, int j){
        if(i>=j)return true;
        if (str.charAt(i)!=str.charAt(j)) return false;
        return checkPalindrome(str,i+1,j-1);
    }
     **/
    // If there is special characters
    private static boolean checkPalindrome(String str, int i, int j){
        if(i>=j)return true;
        if (Character.toLowerCase(str.charAt(i))!=Character.toLowerCase(str.charAt(j))){
            if(!Character.isLetterOrDigit(str.charAt(i))){
                return checkPalindrome(str,i+1,j);
            }
            else if(!Character.isLetterOrDigit(str.charAt(j))){
                return checkPalindrome(str,i,j-1);
            }
            else{
                return false;
            }
        }
        return checkPalindrome(str,i+1,j-1);
    }
}