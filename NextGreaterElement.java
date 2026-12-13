import java.util.*;
public class NextGreaterElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Stack<Integer> set = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!set.empty()&&set.peek()<=arr[i]){
                set.pop();
            }
            if(set.empty()){
                ans[i] = -1;
            }else{
                ans[i] = set.peek();
            }
            set.push(arr[i]);
        }
        for(int i=0;i<n;i++){
            System.out.println(ans[i]+" ");
        }
        sc.close();
    }
}
