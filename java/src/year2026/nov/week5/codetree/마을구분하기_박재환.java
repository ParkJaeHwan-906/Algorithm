package year2026.nov.week5.codetree;

import java.util.*;
import java.io.*;

public class 마을구분하기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n;
    static int[][] board;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());
        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static String solution() {
        List<Integer> list = new ArrayList<>();

        boolean[][] visited = new boolean[n][n];
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(visited[x][y] || board[x][y] == 0)
                    continue;

                list.add(grouping(x, y, visited));
            }
        }

        list.sort(Integer::compareTo);
        StringBuilder sb = new StringBuilder();
        sb.append(list.size()).append('\n');
        for(int i : list)
            sb.append(i).append('\n');

        return sb.toString();
    }

    static int grouping(int x, int y, boolean[][] visited) {
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] {x, y});
        visited[x][y] = true;

        int size = 0;
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            size++;

            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];

                if(isNotBoard(nx, ny) || visited[nx][ny] || board[nx][ny] == 0)
                    continue;

                visited[nx][ny] = true;
                q.offer(new int[] {nx, ny});
            }
        }

        return size;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
