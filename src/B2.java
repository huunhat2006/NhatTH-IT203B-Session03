import java.util.List;
import java.util.stream.Collectors;

public class B2 {
    public static void main(String[] args) {
        List<String> email = List.of(
                "hn@gmail.com",
                "hnhatt@yahoo.com",
                "hnn@gmail.com"
        );
        List<String> gmailUsernames = email.stream().filter(e -> e.endsWith("@gmail.com")).collect(Collectors.toList());
        System.out.println("gmail hop le:");
        gmailUsernames.forEach(username -> System.out.println(username));
    }
}
