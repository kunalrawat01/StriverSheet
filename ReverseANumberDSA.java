import java.util.*;
public class ReverseANumberDSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
        int rev = 0;
        while(n>0){
            int digit = n%10;
            rev = rev*10+digit;
            n/=10;
        }
        System.out.println("Reverse A Number : "+rev);
        sc.close();
    }
}
