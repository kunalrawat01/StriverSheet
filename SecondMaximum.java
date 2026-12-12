import java.util.*;
public class SecondMaximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter an "+n+" Elements : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
                if(arr[i]>max){
                    smax = max;
                    max = arr[i];
                }else if(arr[i]>smax && arr[i] != max){
                            smax = arr[i];
                }
        }
        System.out.println("Maximum Element = "+max);
        if(smax == Integer.MIN_VALUE){
            System.out.println(-1);
        }else{
            System.out.println("Second Maximum Element = "+smax);
        }
        sc.close();
    }
}
