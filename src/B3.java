import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

class UserB3 {
    private String username;
    public UserB3(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }
}
class UserRepository {
    private List<UserB3> users;
    public UserRepository() {
        users =new ArrayList<>();
        users.add(new UserB3("hn"));
        users.add(new UserB3("hnhatt"));
        users.add(new UserB3("hnn"));
    }
    public Optional<UserB3> findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }
}

public class B3 {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();
        Optional<UserB3> user = repository.findUserByUsername("hnhatt");
        
        user.ifPresentOrElse(
            foundUser -> System.out.println("Chao " + foundUser.getUsername()),
            () -> System.out.println("Đăng nhập")
        );
    }
}
