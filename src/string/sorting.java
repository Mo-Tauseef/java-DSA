package string;
import java.util.Arrays;
public class sorting {
    static void main() {
        String s = "tauseef";
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        for (char ele : ch) {
            System.out.print(ele);
        }
        System.out.println();
//        StringBuilder sb = new StringBuilder("grag");
//        char[] arr = sb.toString().toCharArray();
//        Arrays.sort(ch);
//        for (char ele : ch) {
//            System.out.print(ele);
//        }
    }
}
