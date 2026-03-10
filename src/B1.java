import java.util.List;

record User(String username, String email, String status){}

public class B1 {
    public static void main(String[] args) {

        List<User> users = List.of(
                new User("hn", "hn@gmail.com", "active"),
                new User("hnhat", "hnhat@gmail.com", "inactive"),
                new User("hnn", "hnn@gmail.com", "active")
        );

        users.forEach(user ->
                System.out.println(user.username() + "-" + user.email() + "-" + user.status())
        );
    }
}
