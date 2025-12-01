import java.util.List;

//Reverse a string without using built-in methods like reverse().
public class P3 {
    public static void main(String[] args) {
        String s = "vyom";
        List<Character> ch1 = s.chars().mapToObj(c->(char)c).toList();
        System.out.println(ch1);
        for (int i=ch1.size()-1;i>=0;i--){
            System.out.print(ch1.get(i));
        }
    }
}
