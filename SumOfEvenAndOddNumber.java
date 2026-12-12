import java.util.*;
public class SumOfEvenAndOddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter an "+n+" Elements : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int EvenSum = 0;
        int OddSum = 0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                EvenSum+=arr[i];
            }else{
                OddSum+=arr[i];
            }
        }
        System.out.println("Even Sum = "+EvenSum);
        System.out.println("Odd Sum = "+OddSum);
        sc.close();
    }
}
