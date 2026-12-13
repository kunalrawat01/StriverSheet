import java.util.*;
public class FrequencyOfACharaterInAString{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str = sc.nextLine();
        for(int i=0;i<str.length();i++){
                int count = 0;
                boolean visited = false;
                for(int j=0;j<i;j++){
                    if(str.charAt(i) == str.charAt(j)){
                        visited = true;
                        break;
                    }
                }
                if(visited){
                    continue;
                }
                for(int j=0;j<str.length();j++){
                    if(str.charAt(i) == str.charAt(j)){
                        count++;
                    }
                }
                 System.out.println(str.charAt(i)+" occurs "+count+" Times : ");
        }
        sc.close();
    }
}