package repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.sql.Timestamp;

//Mock repository - không cần database
public class MatchRepository {

    public static class MatchHistory {
        public String opponentName;
        public String myResult;
        public long myScore;
        public long opponentScore;
        public Timestamp playedAt;

        public MatchHistory(String opponentName, String myResult, long myScore, long opponentScore, Timestamp playedAt) {
            this.opponentName = opponentName;
            this.myResult = myResult;
            this.myScore = myScore;
            this.opponentScore = opponentScore;
            this.playedAt = playedAt;
        }
    }

    private static Map<String, List<MatchHistory>> matchHistories = new HashMap<>();

    static {
        // Thêm dữ liệu mẫu lịch sử đấu (tỷ số: tính bằng giây, 35-55 giây)
        List<MatchHistory> thien136History = new ArrayList<>();
        thien136History.add(new MatchHistory("root", "WIN", 45000, 48000, new Timestamp(System.currentTimeMillis() - 3600000)));
        thien136History.add(new MatchHistory("admin", "WIN", 38000, 41000, new Timestamp(System.currentTimeMillis() - 7200000)));
        thien136History.add(new MatchHistory("player1", "LOSS", 50000, 45000, new Timestamp(System.currentTimeMillis() - 10800000)));
        thien136History.add(new MatchHistory("player2", "WIN", 48000, 52000, new Timestamp(System.currentTimeMillis() - 14400000)));
        thien136History.add(new MatchHistory("root", "DRAW", 50000, 50000, new Timestamp(System.currentTimeMillis() - 18000000)));
        matchHistories.put("thien136", thien136History);

        List<MatchHistory> rootHistory = new ArrayList<>();
        rootHistory.add(new MatchHistory("thien136", "LOSS", 48000, 45000, new Timestamp(System.currentTimeMillis() - 3600000)));
        rootHistory.add(new MatchHistory("player1", "WIN", 42000, 46000, new Timestamp(System.currentTimeMillis() - 7200000)));
        rootHistory.add(new MatchHistory("admin", "WIN", 40000, 44000, new Timestamp(System.currentTimeMillis() - 10800000)));
        rootHistory.add(new MatchHistory("player2", "WIN", 45000, 52000, new Timestamp(System.currentTimeMillis() - 14400000)));
        matchHistories.put("root", rootHistory);

        List<MatchHistory> adminHistory = new ArrayList<>();
        adminHistory.add(new MatchHistory("thien136", "LOSS", 41000, 38000, new Timestamp(System.currentTimeMillis() - 7200000)));
        adminHistory.add(new MatchHistory("player1", "LOSS", 44000, 40000, new Timestamp(System.currentTimeMillis() - 10800000)));
        adminHistory.add(new MatchHistory("player2", "WIN", 35000, 43000, new Timestamp(System.currentTimeMillis() - 14400000)));
        matchHistories.put("admin", adminHistory);

        List<MatchHistory> player1History = new ArrayList<>();
        player1History.add(new MatchHistory("thien136", "WIN", 45000, 50000, new Timestamp(System.currentTimeMillis() - 10800000)));
        player1History.add(new MatchHistory("root", "LOSS", 46000, 42000, new Timestamp(System.currentTimeMillis() - 7200000)));
        player1History.add(new MatchHistory("admin", "WIN", 40000, 44000, new Timestamp(System.currentTimeMillis() - 14400000)));
        matchHistories.put("player1", player1History);

        List<MatchHistory> player2History = new ArrayList<>();
        player2History.add(new MatchHistory("thien136", "LOSS", 52000, 48000, new Timestamp(System.currentTimeMillis() - 14400000)));
        player2History.add(new MatchHistory("root", "LOSS", 52000, 45000, new Timestamp(System.currentTimeMillis() - 14400000)));
        player2History.add(new MatchHistory("admin", "LOSS", 43000, 35000, new Timestamp(System.currentTimeMillis() - 14400000)));
        matchHistories.put("player2", player2History);
    }

    public void updateMatchResult(int player1Id, int player2Id,
                                  String p1Result, String p2Result,
                                  boolean p1Correct, boolean p2Correct,
                                  long p1TimeMs, long p2TimeMs) {
        // Mock implementation - chỉ log, không lưu
        System.out.println("Match result recorded: P1=" + p1Result + ", P2=" + p2Result);
    }

    public List<MatchHistory> getMatchHistory(String username) {
        // Trả về lịch sử đấu của user
        return matchHistories.getOrDefault(username, new ArrayList<>());
    }
}

