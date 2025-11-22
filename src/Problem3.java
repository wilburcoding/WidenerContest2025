import java.util.*;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int count = 1;
            String s = "";
            while (count < i) {
                s+=(count);
                count+=1;
            }
            while (count > 0) {
                s+=(count);
                count-=1;
            }
            System.out.println(s);
        }
    }
}
