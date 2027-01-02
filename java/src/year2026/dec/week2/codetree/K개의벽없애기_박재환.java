package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class K개의벽없애기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE / 2;

    static final int EMPTY = 0;
    static final int WALL = 1;

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, k;
    static int[][] board;
    static int sx, sy, ex, ey;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine().trim());
        sx = Integer.parseInt(st.nextToken()) - 1;
        sy = Integer.parseInt(st.nextToken()) - 1;

        st = new StringTokenizer(br.readLine().trim());
        ex = Integer.parseInt(st.nextToken()) - 1;
        ey = Integer.parseInt(st.nextToken()) - 1;

        return solution();
    }

    static int solution() {
        Queue<int[]> q = new ArrayDeque<>();
        int[][][] cost = new int[n][n][k + 1];
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++)
                Arrays.fill(cost[x][y], INF);
        }

        q.offer(new int[] {sx, sy, 0, 0});      // [x, y, block, cost]
        cost[sx][sy][0] = 0;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int block = cur[2];
            int accCost = cur[3];

            for(int dir = 0; dir < 4; dir++) {
                int nx = x + dx[dir];
                int ny = y + dy[dir];

                if(isNotBoard(nx, ny))
                    continue;

                if(board[nx][ny] == 1 && block + 1 <= k) {
                    if(cost[nx][ny][block + 1] > accCost + 1) {
                        cost[nx][ny][block + 1] = accCost + 1;
                        q.offer(new int[] {nx, ny, block + 1, accCost + 1});
                    }
                } else if(board[nx][ny] == 0) {
                    if(cost[nx][ny][block] > accCost + 1) {
                        cost[nx][ny][block] = accCost + 1;
                        q.offer(new int[] {nx, ny, block, accCost + 1});
                    }
                }
            }
        }

        return getMinCost(cost);
    }

    static int getMinCost(int[][][] cost) {
        int min = INF;
        for(int i : cost[ex][ey]) {
            min = Math.min(i, min);
        }
        return min == INF ? -1 : min;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
