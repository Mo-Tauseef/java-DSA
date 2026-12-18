package string;

public class append {
    static void main() {
        StringBuilder s = new StringBuilder("abc");
        System.out.println(s);
        s.append(35);
        System.out.println(s);
        char[] ch = {'a','d','c','k'};
        s.append(ch);
        System.out.println(s);
        StringBuilder t = new StringBuilder("pqr");
        s.append(t);
        System.out.println(s);
    }
}
