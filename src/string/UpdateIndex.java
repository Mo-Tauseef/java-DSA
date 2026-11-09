package string;

public class UpdateIndex {
    static void main() {
        String s = "rahgav";
        String str = "";
        for(int i=0; i<s.length(); i++){
            if(i%2==0) str += 'a';
            else str += s.charAt(i);
        }
        System.out.println(str);

    }
}
