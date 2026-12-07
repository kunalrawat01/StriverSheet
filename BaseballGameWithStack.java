import java.util.*;
public class BaseballGameWithStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        System.out.println("Enter a String : ");
        int n = sc.nextInt();
        System.out.println("Enter operations : ");
        for(int i=0;i<n;i++){
            String op = sc.next();
            if(op.equals("C")){
            st.pop();
            }else if(op.equals("D")){
                st.push(st.peek()*2);
            }else if(op.equals("+")){
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
            }else{
                st.push(Integer.parseInt(op));
            }
        }
        int sum = 0;
        while(!st.isEmpty()){
            sum = sum+st.pop();
        }
        System.out.println("Total Score = "+sum);
        sc.close();
    }
}
