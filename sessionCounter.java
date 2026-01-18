import java.util.HashSet;
import java.util.Set;

public class SessionCounter {
    public static void main(String[] args) {
        Set<String> sessions = new HashSet<>();
        sessions.add("s1");
        sessions.add("s2");
        sessions.add("s1");
        System.out.println(sessions.size());
    }
}
