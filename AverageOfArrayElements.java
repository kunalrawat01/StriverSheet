import java.util.*;
public class AverageOfArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter An Array Size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter an "+n+" Elemnets : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int count = 0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            count++;
        }
        double avg = (double)sum/count;
        System.out.println(avg);
        sc.close();
    }
}
