import java.util.*;
public class Problem6 {
    public static int sum(int num) {
        int su = 0;
        for (int i = 0; i < num-1;i++) {
            su+=i+1;
        }
        return su;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int max = 1;
        for (int i = 1; i <= num;i++) {

            if (sum(i) >= num) {
                break;
            }
            if (((num) - sum(i)) % i == 0) {

                max = i;
            }

        }
        System.out.println(max >= 2 ? max : "IMPOSSIBLE");

    }
}
