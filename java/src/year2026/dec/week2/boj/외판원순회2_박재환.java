package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 외판원순회2_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE / 2;

    static int n;
    static int[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());
        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }
        return solution();
    }

    static int FULL;
    static int solution() {
        FULL = (1 << n) - 1;
        int[][] cost = new int[n][FULL + 1];
        for(int i = 0; i < n; i++)
            Arrays.fill(cost[i], -1);
        return findBestRoute(0, (1 << 0), cost);
    }

    static int findBestRoute(int cur, int state, int[][] cost) {
        if(state == FULL) {
            if(board[cur][0] != 0)
                return board[cur][0];
            return INF;
        }

        if(cost[cur][state] != -1) {
            return cost[cur][state];
        }

        cost[cur][state] = INF;
        for(int next = 0; next < n; next++) {
            if((state & (1 << next)) != 0)      // 이미 방문한 경우
                continue;
            if(board[cur][next] == 0)           // 연결되어 있지 않은 경우
                continue;

            int nextState = state | (1 << next);
            int nextCost = findBestRoute(next, nextState, cost);
            cost[cur][state] = Math.min(cost[cur][state], board[cur][next] + nextCost);
        }
        return cost[cur][state];
    }
}
