package string;

public class equalsoperator {
    static void main() {
        String s = "abcxyz";
        String a = "abcxyz";
        String b = new String(s);
        String c = "abc";
        c = c + "xyz";
        System.out.println(s==b);
        System.out.println(s.equals(c));
        System.out.println(s.compareTo(c));
    }
}
