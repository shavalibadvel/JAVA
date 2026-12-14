package com.ipl;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public final class ScenariosTestUtils {

    private ScenariosTestUtils() {}

    public static String[] match(String id, String season, String team1, String team2, String winner) {
        String[] m = new String[18];
        m[0]  = id;
        m[1]  = season;
        m[4]  = team1;
        m[5]  = team2;
        m[10] = winner;
        return m;
    }

    public static String[] delivery(String matchId, String bowlingTeam, String bowler,
                                    String batsmanRuns, String wide, String noball,
                                    String extraRuns, String dismissalKind, String fielder) {
        String[] d = new String[21];
        d[0]  = matchId;
        d[1]  = "1";
        d[2]  = "battingTeam";
        d[3]  = bowlingTeam;
        d[8]  = bowler;
        d[10] = wide;
        d[13] = noball;
        d[15] = batsmanRuns;
        d[16] = extraRuns;
        d[19] = dismissalKind;
        d[20] = fielder;
        return d;
    }

    public static List<String[]> balls(String matchId, String bowlingTeam, String bowler, int count, int runs) {
        List<String[]> out = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            out.add(delivery(matchId, bowlingTeam, bowler, String.valueOf(runs), "0", "0", "0", "", ""));
        }
        return out;
    }

    public static String captureStdout(Runnable r) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        System.setOut(new PrintStream(buf));
        try { r.run(); } finally { System.setOut(orig); }
        return buf.toString();
    }
}