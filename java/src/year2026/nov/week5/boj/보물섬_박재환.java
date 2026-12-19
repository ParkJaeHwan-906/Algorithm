package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 보물섬_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final char LAND = 'L';
    static final char WATER = 'W';

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, m;
    static char[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new char[n][m];
        for(int x = 0; x < n; x++) {
            String line = br.readLine().trim();
            for(int y = 0; y < m; y++)
                board[x][y] = line.charAt(y);
        }

        return solution();
    }

    static int solution() {
        int max = 0;
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(board[x][y] == WATER)
                    continue;
                max = Math.max(findMaxShortestRoute(x, y), max);
            }
        }
        return max;
    }

    static int findMaxShortestRoute(int x, int y) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][m];

        q.offer(new int[] {x, y, 0});
        visited[x][y] = true;

        int max = 0;
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            max = Math.max(cur[2], max);
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny) || board[nx][ny] == WATER || visited[nx][ny])
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[] {nx, ny, cur[2] + 1});
            }
        }
        return max;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= m;
    }
}
