import java.util.*;
public class ContainerWithMostWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int left = 0,right = n-1,max = 0;
        while(left < right){
            int water = Math.min(arr[left],arr[right])*(right-left);
            max = Math.max(max,water);
            if(arr[left] < arr[right]){
                left++;
            }else{
                right--;
            }
        }
        System.out.println(max);
        sc.close();
    }
}
