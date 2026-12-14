package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 회장뽑기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE / 2;

    static int n;
    static int[][] connections;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());
        connections = new int[n + 1][n + 1];
        for(int i = 0; i <= n; i++) {
            Arrays.fill(connections[i], INF);
            connections[i][i] = 0;
        }
        while(true) {
            st = new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            if(a == -1 && b == -1)
                break;
            connections[a][b] = 1;
            connections[b][a] = 1;
        }

        return solution();
    }

    static String solution() {
        for(int mid = 1; mid <= n; mid++) {
            for(int start = 1; start <= n; start++) {
                for(int end = 1; end <= n; end++) {
                    connections[start][end] = Math.min(
                            connections[start][end],
                            connections[start][mid] + connections[mid][end]
                    );
                }
            }
        }

        int candScore = INF;
        List<Integer> candList = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            int score = 0;
            for (int j = 1; j <= n; j++) {
                score = Math.max(score, connections[i][j]);
            }
            if (score < candScore) {
                candList.clear();
                candList.add(i);
                candScore = score;
            } else if (score == candScore) {
                candList.add(i);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(candScore).append(' ').append(candList.size()).append('\n');
        for (int candidate : candList) {
            sb.append(candidate).append(' ');
        }

        return sb.toString();
    }
}
