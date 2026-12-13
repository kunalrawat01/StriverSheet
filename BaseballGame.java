import java.util.*;
public class BaseballGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Stack<Integer> set = new Stack<>();
        for(int i=0;i<n;i++){
            String op = sc.next();
            if(op.equals("C")){
                set.pop();
            }else if(op.equals("D")){
                set.push(set.peek()*2);
            }else if(op.equals("+")){
                int a = set.pop();
                int b = set.peek();
                set.push(a);
                set.push(a+b);
            }else{
                set.push(Integer.parseInt(op));
            }
        }
        int sum = 0;
        for(int x : set){
            sum+=x;
        }
        System.out.println(sum);
        sc.close();
    }
}
