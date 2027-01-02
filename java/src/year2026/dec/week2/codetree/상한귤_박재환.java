package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 상한귤_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int EMPTY = 0;
    static final int MANDARIN = 1;
    static final int SPOILED_MANDARIN = 2;

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n, k;
    static int[][] board;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            // { 0 : 빈 칸, 1 : 정상 귤, 2 : 상한 귤 }
            for(int y = 0; y < n; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());
            }
        }

        return solution();
    }

    static String solution() {
        Queue<int[]> q = new ArrayDeque<>();    // [x, y, time]
        int[][] timeBoard = new int[n][n];
        for(int x = 0; x < n; x++)
            Arrays.fill(timeBoard[x], Integer.MAX_VALUE);

        findSpoiledMandarin(q, timeBoard);

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int time = cur[2];

            for(int dir = 0; dir < 4; dir++) {
                int nx = x + dx[dir];
                int ny = y + dy[dir];

                if(isNotBoard(nx, ny))           // 격자를 벗어나는 경우
                    continue;
                if(board[nx][ny] == EMPTY)      // 빈 칸인 경우
                    continue;
                if(timeBoard[nx][ny] <= time + 1)   // 이전에 이미 방문했던 경우
                    continue;

                timeBoard[nx][ny] = time + 1;
                q.offer(new int[]{nx, ny, time + 1});
            }
        }

        checkNormalMandarin(timeBoard);

        return getResult(timeBoard);
    }

    private static String getResult(int[][] timeTable) {
        StringBuilder sb = new StringBuilder();
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++)
                sb.append(timeTable[x][y]).append(' ');
            sb.append('\n');
        }
        return sb.toString();
    }

    private static void checkNormalMandarin(int[][] timeTable) {
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(timeTable[x][y] == Integer.MAX_VALUE)
                    timeTable[x][y] = -2;
            }
        }
    }

    private static void findSpoiledMandarin(Queue<int[]> q, int[][] timeBoard) {
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(board[x][y] == SPOILED_MANDARIN) {
                    q.offer(new int[] {x, y, 0});
                    timeBoard[x][y] = 0;
                } else if(board[x][y] == EMPTY) {
                    timeBoard[x][y] = -1;
                }
            }
        }
    }

    private static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
