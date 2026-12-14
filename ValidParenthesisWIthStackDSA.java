import java.util.*;
public class ValidParenthesisWIthStackDSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        Stack<Character> set = new Stack<>();
        boolean valid = true;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
                if(ch == '('|| ch == '{'|| ch == '['){
                    set.push(ch);
                }else{
                    if(set.empty()){
                        valid = false;
                        break;
                    }
                    char top = set.pop();
                    if((ch == ')' && top != '(')||(ch == '}'&& top != '{')||(ch == ']'&&top!='[')){
                    valid = false;
                    break;
                }
                }
        }
        if(!set.empty()){
            valid = false;
        }
        System.out.println(valid);
        sc.close();
    }
}
