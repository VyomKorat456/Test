import java.util.Set;
import java.util.stream.Collectors;

public class P17 {
    public static void main(String[] args) {
        String input = "listen";
        String input2 = "word";
        Set<Character> counts = input.chars()
                .mapToObj(c->(char)c).collect(Collectors.toSet());
        Set<Character> counts2 = input2.chars()
                .mapToObj(c->(char)c).collect(Collectors.toSet());

        if(counts.containsAll(counts2)&&counts.size()==counts2.size()){
            System.out.println("this is right");
        }
        else {
            System.out.println("this is not right");
        }
    }
}
