import java.util.*;
public class Problem4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String in = sc.nextLine();
        int sum = 0;
        for (int i = 0 ; i < in.length(); i++) {
            sum+=Math.pow(Integer.parseInt(in.substring(i, i+1)), i+1);
        }
        System.out.println(sum == Integer.parseInt(in) ? "YES" : "NO");
    }
}
