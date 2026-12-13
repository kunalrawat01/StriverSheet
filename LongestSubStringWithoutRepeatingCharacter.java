import java.util.*;
public class LongestSubStringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter An String : ");
        String str = sc.nextLine();
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int max = 0;
        for(int right=0;right<str.length();right++){
            char ch = str.charAt(right);
            if(map.containsKey(ch)){
                left = Math.max(left ,map.get(ch)+1);
            }
            map.put(ch , right);
            max = Math.max(max,right-left+1);
        }
        System.out.println("Longest Substring is = "+max);
        sc.close();
    }
}
