import java.util.*;

record Post(List<String> tags) {}
public class B6 {
    public static void main(String[] args) {
        List<Post> posts = List.of(
                new Post(List.of("java", "js")),
                new Post(List.of("python", "html"))
        );
        List<String> allTags = posts.stream()
                .flatMap(p -> p.tags().stream())
                .toList();
        System.out.println(allTags);
    }
}