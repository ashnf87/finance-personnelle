package store;

import model.User;

import java.util.ArrayList;
import java.util.List;

public class UserStore {

    private static final List<User> users = new ArrayList<>();

    static {
        seed();
    }

    private static void seed() {
        if (users.isEmpty()) {
            users.add(new User("Admin", "admin@finance.app", "1234"));
            users.add(new User("Demo", "demo@finance.app", "demo"));

            System.out.println("🌱 Seed utilisateurs créé");
        }
    }

    public static void add(User user) {
        users.add(user);
    }

    public static User findByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public static List<User> getAll() {
        return users;
    }
}
