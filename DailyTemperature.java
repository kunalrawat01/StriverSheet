import java.util.*;
public class DailyTemperature {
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
            while(!set.empty()&&arr[set.peek()]<=arr[i]){
                set.pop();
            }
            if(set.empty()){
                ans[i] = 0;
            }else{
                ans[i] = set.peek()-i;
            }
            set.push(i);
        }
        for(int i=0;i<n;i++){
        System.out.print(ans[i]+" ");
        }
        sc.close();
    }
}
