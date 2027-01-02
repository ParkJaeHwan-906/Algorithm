package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class K번최댓값으로이동하기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, k;
    static int[][] board;
    static int sx, sy;
    static String init(BufferedReader br) throws IOException {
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

        return solution();
    }

    static String solution() {
        int x = sx, y = sy;
        while(k-- > 0) {
            int curValue = board[x][y];

            Queue<int[]> q = new ArrayDeque<>();
            boolean[][] visited = new boolean[n][n];

            q.offer(new int[] {x, y});
            visited[x][y] = true;

            int bestValue = -1;
            int bestX = n;
            int bestY = n;
            while(!q.isEmpty()) {
                int[] cur = q.poll();
                for(int dir = 0; dir < 4; dir++) {
                    int nx = cur[0] + dx[dir];
                    int ny = cur[1] + dy[dir];

                    if(nx < 0 || ny < 0 || nx >= n || ny >= n || visited[nx][ny])
                        continue;
                    if(board[nx][ny] >= curValue)
                        continue;

                    if(bestValue < board[nx][ny]
                        || (bestValue == board[nx][ny] && bestX > nx)
                            || (bestValue == board[nx][ny] && bestX == nx && bestY > ny)) {
                        bestValue = board[nx][ny];
                        bestX = nx;
                        bestY = ny;
                    }

                    visited[nx][ny] = true;
                    q.offer(new int[] {nx, ny});
                }
            }

            if(bestValue == -1)
                break;

            x = bestX;
            y = bestY;
        }

        return String.format("%d %d", x + 1, y + 1);
    }
}
