package repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Mock repository không cần database - sử dụng HashMap
public class UserRepository {
    private static Map<String, User> users = new HashMap<>();
    private static int nextId = 1;

    static {
        // Thêm user mẫu có dữ liệu thống kê
        users.put("thien136", new User(1, "thien136", 15, 3, 8, 26));
        users.put("root", new User(2, "root", 20, 5, 10, 35));
        users.put("admin", new User(3, "admin", 12, 2, 5, 19));
        users.put("player1", new User(4, "player1", 18, 4, 7, 29));
        users.put("player2", new User(5, "player2", 10, 1, 6, 17));
        nextId = 6;
    }

    public static class User {
        public int id;
        public String username;
        public int totalWins;
        public int totalDraws;
        public int totalLosses;
        public int totalMatches;

        public User(int id, String username, int wins, int draws, int losses, int matches) {
            this.id = id;
            this.username = username;
            this.totalWins = wins;
            this.totalDraws = draws;
            this.totalLosses = losses;
            this.totalMatches = matches;
        }

        public int getPoints() {
            return totalWins * 3 + totalDraws;
        }
    }

    public boolean register(String username, String password) {
        // Đăng ký user mới
        if (users.containsKey(username)) {
            System.out.println("Registration error: Username already exists");
            return false;
        }
        users.put(username, new User(nextId++, username, 0, 0, 0, 0));
        System.out.println("Registration success: " + username);
        return true;
    }

    public User login(String username, String password) {
        // Đăng nhập (ignore password vì là mock)
        if (users.containsKey(username)) {
            System.out.println("Login success: " + username);
            return users.get(username);
        }
        System.out.println("Login error: User not found");
        return null;
    }

    public List<User> getLeaderboard() {
        // Trả về danh sách tất cả users
        List<User> leaderboard = new ArrayList<>(users.values());
        leaderboard.sort((a, b) -> {
            int pointsA = a.getPoints();
            int pointsB = b.getPoints();
            if (pointsA != pointsB) return pointsB - pointsA;
            return b.totalWins - a.totalWins;
        });
        return leaderboard;
    }

    public User getUserStats(String username) {
        return users.get(username);
    }
}

