import java.util.*;

record UserB5(String username) {}

public class B5 {
    public static void main(String[] args) {
        List<UserB5> users = List.of(
                new UserB5("hnhatt"),
                new UserB5("hnhattttttt"),
                new UserB5("hn"),
                new UserB5("hnhat"),
                new UserB5("hnn")
        );
        users.stream()
                .sorted(Comparator.comparingInt((UserB5 u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}