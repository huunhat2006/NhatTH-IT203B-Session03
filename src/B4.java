import java.util.*;

record UserB4(String username) {}
public class B4 {
    public static void main(String[] args) {
        List<UserB4> users = List.of(
                new UserB4("hnhat"),
                new UserB4("bach"),
                new UserB4("thanh"),
                new UserB4("bach")
        );
        Set<UserB4> uniqueSet = new LinkedHashSet<>(users);
        List<UserB4> uniqueUsers = new ArrayList<>(uniqueSet);
        uniqueUsers.forEach(u -> System.out.println(u.username()));
    }
}