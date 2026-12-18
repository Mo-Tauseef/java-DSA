package string;

public class modifycharInString {
    static void main() {
        String s = "hello";
//        heylo kerna hai
//        2nd index change to y
        s = s.substring(0,2) + 'y' + s.substring(3);
        System.out.println(s);
    }
}
