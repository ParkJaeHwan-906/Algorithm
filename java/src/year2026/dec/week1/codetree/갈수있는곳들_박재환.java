package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 갈수있는곳들_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, k;
    static int[][] board;
    static Queue<int[]> q;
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

        q = new ArrayDeque<>();
        for(int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine().trim());
            q.offer(new int[] {
                    Integer.parseInt(st.nextToken()) - 1,
                    Integer.parseInt(st.nextToken()) - 1
            });
        }

        return solution();
    }

    static int solution() {
        int count = 0;
        boolean[][] visited = new boolean[n][n];
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(visited[cur[0]][cur[1]])
                continue;
            count++;
            visited[cur[0]][cur[1]] = true;
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(nx < 0 || ny < 0 || nx >= n || ny >= n || visited[nx][ny] || board[nx][ny] == 1)
                    continue;
                q.offer(new int[] {nx, ny});
            }
        }
        return count;
    }
}
