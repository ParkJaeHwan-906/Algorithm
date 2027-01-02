package year2026.nov.week5.codetree;

import java.util.*;
import java.io.*;

public class 안전지대_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, m;
    static int[][] board;
    static int k;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        k = 0;
        board = new int[n][m];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < m; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());
                k = Math.max(k, board[x][y]);
            }
        }

        return solution();
    }

    static String solution() {
        int depth = 0;
        int max = 0;
        for(int i = 1; i <= k; i++) {
            int groupCount = checkSafeArea(i);
            if(groupCount > max) {
                max = groupCount;
                depth = i;
            }
        }
        return max == 0 ?
                "1 0" : String.format("%d %d", depth, max);
    }

    static int checkSafeArea(int depth) {
        int groupCount = 0;
        boolean[][] visited = new boolean[n][m];
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(board[x][y] <= depth || visited[x][y])
                    continue;
                grouping(x, y, visited, depth);
                groupCount++;
            }
        }
        return groupCount;
    }

    static void grouping(int x, int y, boolean[][] visited, int depth) {
        Queue<int[]> q = new ArrayDeque<>();

        visited[x][y] = true;
        q.offer(new int[]{x, y});

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny) || visited[nx][ny] || board[nx][ny] <= depth)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny});
            }
        }
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= m;
    }
}
