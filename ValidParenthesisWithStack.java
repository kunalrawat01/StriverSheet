import java.util.*;
public class ValidParenthesisWithStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        System.out.println("Enter operations : ");
        String str = sc.nextLine();
        sc.close();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else{
                    if(st.isEmpty()){
                        System.out.println("False");
                        return;
                    }
                    char top = st.pop();
                    if(ch == ')' && top != '(' || ch == ']' && top != '[' || ch == '}' && top != '{'){
                        System.out.println("False");
                        return;
                    }
            }
        }
        System.out.println(st.isEmpty());
        sc.close();
    }
}
