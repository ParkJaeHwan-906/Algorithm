package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 우리는하나_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};


    static int n, k, u, d;
    static int[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        u = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static int maxCount;
    static int solution() {
        maxCount = 0;
        findStartLocs(0, 0, new int[k]);
        return maxCount;
    }

    static void findStartLocs(int id, int selectedId, int[] selected) {
        if(selectedId == k) {
            maxCount = Math.max(
                    maxCount,
                    visitBuilding(selected)
            );
            return;
        }

        if(id == (n * n))
            return;

        selected[selectedId] = id;
        findStartLocs(id + 1, selectedId + 1, selected);
        findStartLocs(id + 1, selectedId, selected);
    }

    static int visitBuilding(int[] selected) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];
        int count = 0;
        for(int loc : selected) {
            int x = loc / n;
            int y = loc % n;
            q.offer(new int[] {x, y});
            visited[x][y] = true;
        }

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            count++;

            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];

                if(nx < 0 || ny < 0 || nx >= n || ny >= n || visited[nx][ny])
                    continue;

                int diff = Math.abs(board[nx][ny] - board[cur[0]][cur[1]]);
                if(u <= diff && d >= diff) {
                    visited[nx][ny] = true;
                    q.offer(new int[] {nx, ny});
                }
            }
        }

        return count;
    }
}
