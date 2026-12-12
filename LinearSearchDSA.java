import java.util.*;
public class LinearSearchDSA{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array "+n+" Elements : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter Target Element : ");
        int target = sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i] == target){
                System.out.println("Found At "+i+" index : ");
            }
        }
        sc.close();
    }
}