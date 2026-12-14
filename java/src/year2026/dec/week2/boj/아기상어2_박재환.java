package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 아기상어2_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1, 1, 1, -1, -1};
    static final int[] dy = {1, 0, -1, 0, 1, -1, 1, -1};

    static int n, m;
    static int[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][m];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < m; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static int solution() {
        Queue<int[]> q = new ArrayDeque<>();
        int[][] cost = new int[n][m];
        for(int i = 0; i < n; i++)
            Arrays.fill(cost[i], Integer.MAX_VALUE);

        findSharkLocs(q, cost);

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            for(int dir = 0; dir < 8; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];

                if(isNotBoard(nx, ny)
                    || cost[nx][ny] <= cur[2] + 1)
                    continue;

                cost[nx][ny] = cur[2] + 1;
                q.offer(new int[]{nx, ny, cost[nx][ny]});
            }
        }

        return getMaxDist(cost);
    }

    static void findSharkLocs(Queue<int[]> q, int[][] cost) {
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(board[x][y] == 1) {
                    q.offer(new int[] {x, y, 0});
                    cost[x][y] = 0;
                }
            }
        }
    }

    static int getMaxDist(int[][] cost) {
        int max = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++)
                max = Math.max(max, cost[i][j]);
        }
        return max;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= m;
    }
}
