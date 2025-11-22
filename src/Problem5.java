import java.util.*;
public class Problem5 {
    public static int reverse(int num) {
        if (num % 2 == 0) {
            String newS = "";
            String numS = String.valueOf(num);
            for (int i = numS.length()-1; i >= 0; i--) {
                newS += numS.substring(i, i+1);
            }
            return Integer.parseInt(newS);
        }
        return num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String s = "";
        for (int i = 1; i <= 10; i++) {
            s += reverse(i * num) + " ";
        }
        System.out.println(s);
    }
}
