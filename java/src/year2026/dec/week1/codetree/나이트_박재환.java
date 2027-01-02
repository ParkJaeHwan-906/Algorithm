package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 나이트_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {-1, -2, -2, -1, 1, 2, 2, 1};
    static final int[] dy = {-2, -1, 1, 2, 2, 1, -1, -2};

    static int n;
    static int sx, sy, ex, ey;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());

        st = new StringTokenizer(br.readLine().trim());
        sx = Integer.parseInt(st.nextToken()) - 1;
        sy = Integer.parseInt(st.nextToken()) - 1;
        ex = Integer.parseInt(st.nextToken()) - 1;
        ey = Integer.parseInt(st.nextToken()) - 1;

        return solution();
    }

    static int solution() {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        q.offer(new int[]{sx, sy, 0});
        visited[sx][sy] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(cur[0] == ex && cur[1] == ey)
                return cur[2];
            for(int dir = 0; dir < 8; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];

                if(isNotBoard(nx, ny) || visited[nx][ny])
                    continue;

                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny, cur[2] + 1});
            }
        }

        return -1;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
