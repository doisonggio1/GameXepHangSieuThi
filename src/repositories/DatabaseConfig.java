package repositories;


public class DatabaseConfig {
    public static final String DB_URL = "jdbc:mysql://localhost:3306/gamexephang";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "3655871";

    // Kiểm tra kết nối có hợp lệ không
    public static boolean isConfigured() {
        return !DB_PASSWORD.equals("3655871");
    }
}
