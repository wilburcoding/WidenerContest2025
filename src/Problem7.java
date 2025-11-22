import java.util.Arrays;
import java.util.Scanner;

public class Problem7 {
    public static boolean process(String s) {
        //checking patterns
        String[] cut = s.split("");
        if (cut[1].equals("2") && cut[3].equals("3") && cut[4].equals("9")) {
            return true;
        }
        if (cut[0].equals("2") && cut[3].equals("3") && cut[4].equals("9")) {
            if (cut[1].equals("0") || cut[1].equals("2") || cut[1].equals("3")) {
                return true;
            }
        }
        if (cut[0].equals("2") && cut[1].equals("3") && cut[4].equals("9")) {
            if (cut[3].equals("0") || cut[3].equals("3") || cut[3].equals("9")) {
                return true;
            }
        }

        if(cut[0].equals("2") && cut[1].equals("3") && cut[3].equals("9")) {
            return true;
        }
        return false;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxHour = sc.nextInt();
        int maxMin = sc.nextInt();
        int count = 0;
        for (int i = 0; i <= maxHour-1; i++) {
            for (int j = 0; j <= maxMin-1;j++) {
                String is = String.valueOf(i);
                if (i < 10) {
                    is = "0" + i;
                }
                String js = String.valueOf(j);
                if (j < 10) {
                    js = "0" + j;
                }
                if (process(is + ":" + js)) {
                    count+=1;
                }
            }
        }
        System.out.println(count);
    }
}
