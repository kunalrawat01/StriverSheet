import java.util.*;
public class ValidPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter An String : ");
        String str = sc.nextLine();
        str = str.toLowerCase();
        int left = 0;
        int right = str.length()-1;
        boolean palindrome = true;
        while(left < right){
            if(!Character.isLetterOrDigit(str.charAt(left))){
                left++;
            }else if(!Character.isLetterOrDigit(str.charAt(right))){
                right--;
            }else if(str.charAt(left) != str.charAt(right)){
                        palindrome = false;
                        break;
            }else{
                left++;
                right--;
            }
        }
        System.out.println(palindrome);
        sc.close();
    }
}
