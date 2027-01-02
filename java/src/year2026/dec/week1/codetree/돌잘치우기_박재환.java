package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 돌잘치우기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, k, m;
    static int[][] board;
    static List<int[]> rocks;
    static int[][] startLocs;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        rocks = new ArrayList<>();
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());
                if(board[x][y] == 1)
                    rocks.add(new int[] {x, y});
            }
        }

        startLocs = new int[k][];
        for(int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine().trim());
            startLocs[i] = new int[] {
                    Integer.parseInt(st.nextToken()) - 1,
                    Integer.parseInt(st.nextToken()) - 1
            };
        }

        return solution();
    }

    static int max;
    static int solution() {
        max = 0;

        removeRocks(0, 0, new int[m]);
        return max;
    }

    static void removeRocks(int id, int selectedId, int[] selected) {
        if(selectedId == m) {
            move(selected);
            return;
        }

        if(id == rocks.size())
            return;

        removeRocks(id + 1, selectedId, selected);
        selected[selectedId] = id;
        removeRocks(id + 1, selectedId + 1, selected);
    }

    static void move(int[] selected) {
        for(int id : selected) {
            board[rocks.get(id)[0]][rocks.get(id)[1]] = 0;
        }

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];
        for(int[] startLoc : startLocs) {
            q.offer(startLoc);
            visited[startLoc[0]][startLoc[1]] = true;
        }

        int count = 0;
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            count++;
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(nx < 0 || ny < 0 || nx >= n || ny >= n || visited[nx][ny] || board[nx][ny] == 1)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[] {nx, ny});
            }
        }

        for(int id : selected) {
            board[rocks.get(id)[0]][rocks.get(id)[1]] = 1;
        }

        max = Math.max(max, count);
    }
}