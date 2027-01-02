package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 비를피하기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, h, m;
    static int[][] board;
    static Queue<int[]> q;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());       // 격자 크기
        h = Integer.parseInt(st.nextToken());       // 사람 수
        m = Integer.parseInt(st.nextToken());       // 비를 피할 수 있는 장소 수

        board = new int[n][n];
        q = new ArrayDeque<>();
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            /**
             * 0 : 빈칸
             * 1 : 벽
             * 2 : 사람
             * 3 : 비를 피할 수 있는 장소
             */
            for(int y = 0; y < n; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());

                if(board[x][y] == 3)
                    q.offer(new int[]{x, y, 0});
            }
        }

        return solution();
    }

    static String solution() {
        int[][] resultBoard = new int[n][n];
        boolean[][] visited = new boolean[n][n];
        for(int[] temp : q)
            visited[temp[0]][temp[1]] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            if(board[cur[0]][cur[1]] == 2) {
                resultBoard[cur[0]][cur[1]] = cur[2];
            }

            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny) || visited[nx][ny] || board[nx][ny] == 1)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny, cur[2] + 1});
            }
        }

        return resultToString(resultBoard);
    }

    static String resultToString(int[][] arr) {
        StringBuilder sb = new StringBuilder();
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(board[x][y] == 2 && arr[x][y] == 0)
                    sb.append(-1).append(' ');
                else
                    sb.append(arr[x][y]).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
