package year2026.nov.week5.codetree;

import java.util.*;
import java.io.*;

public class 두방향탈출가능여부판별하기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();

    }

    static final int[] dx = {0, 1};
    static final int[] dy = {1, 0};

    static int n, m;
    static int[][] grid;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            for (int j = 0; j < m; j++)
                grid[i][j] = Integer.parseInt(st.nextToken());
        }
        return solution() ? 1 : 0;
    }

    static boolean solution() {
        boolean[][] visited = new boolean[n][m];
        visited[0][0] = true;
        return findRoute(0, 0, visited);
    }

    static boolean findRoute(int x, int y, boolean[][] visited) {
        if(x == n - 1 && y == m - 1) {
            return true;
        }
        boolean find = false;
        for(int dir = 0; dir < 2; dir++) {
            int nx = x + dx[dir];
            int ny = y + dy[dir];
            if(isNotBoard(nx, ny) || grid[nx][ny] == 0 || visited[nx][ny])
                continue;
            visited[nx][ny] = true;
            find |= findRoute(nx, ny, visited);
        }
        return find;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= m;
    }
}
