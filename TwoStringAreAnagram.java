import java.util.*;
public class TwoStringAreAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        if(str1.length() != str2.length()){
            System.out.println("Not Anagram : ");
        }else{
            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            if(Arrays.equals(arr1 ,arr2)){
                System.out.println("Two String Are Anagram : ");
            }else{
                System.out.println("Two String Are Not Anagram : ");
            }
        }
        sc.close();
    }
}
