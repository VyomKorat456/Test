import java.util.Optional;
import java.util.Scanner;

public class P13 {
    public static void main(String[] args) {
        System.out.println("enter something");
        Scanner sc = new Scanner(System.in);
        System.out.println(Optional.ofNullable(sc.nextLine())
                .filter(s->!s.isBlank())
                .orElse("No valid input!"));
    }
}
