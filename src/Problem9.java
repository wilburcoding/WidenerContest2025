import java.lang.reflect.Array;
import java.util.*;

public class Problem9 {
    static public ArrayList<String> solutions = new ArrayList<>();
    public static void search(ArrayList<String> hints, String str, int str_len) {
        System.out.println(str);
        System.out.println(hints);
        if (str.length() == str_len) {
            solutions.add(str);
        }

        for (int i = 0; i < hints.size(); i++) {
            ArrayList<String> hcopy = (ArrayList<String>) hints.clone();
            int index = Integer.parseInt(hcopy.get(i).split("-")[0]);
            String strNew =hcopy.get(i).split("-")[1];


            //check if possible
            if (str.length() >= index) {

                //checking matching
                String from = str.substring(index-1);
                String insert = strNew;
                if (from.equals(insert.substring(0, from.length()))) {
                    String newStr = str.substring(index - 1) + insert;
                    hcopy.remove(i);
                    search(hcopy, newStr, str_len);

                }
            }else {
                if (str.length() == index-1) {
                    String newStr = str + strNew;
                    hcopy.remove(i);
                    search(hcopy, newStr, str_len);
                }

            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String l1 = sc.nextLine();

        int num_hints = Integer.parseInt(l1.split(" ")[0]);
        int str_length = Integer.parseInt(l1.split(" ")[1]);
        ArrayList<String> hints = new ArrayList<>();
        for (int i = 0; i < num_hints;i++) {
            String line = sc.nextLine();
            hints.add(Integer.parseInt(line.split(" ")[0]) + "-" + line.split(" ")[1]);
        }

        search(hints, "", str_length);
        System.out.println(Arrays.toString(solutions.toArray()));
    }
}
