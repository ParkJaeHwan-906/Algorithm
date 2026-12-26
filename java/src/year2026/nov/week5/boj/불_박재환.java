package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 불_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final char EMPTY = '.';
    static final char WALL = '#';
    static final char FIRE = '*';

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static class Loc {
        int x, y;
        Loc(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static int w, h;
    static char[][] board;
    static Loc start;
    static Queue<Loc> fires;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int tc = Integer.parseInt(br.readLine().trim());
        while(tc-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            w = Integer.parseInt(st.nextToken());
            h = Integer.parseInt(st.nextToken());

            board = new char[h][w];
            for(int x = 0; x < h; x++) {
                String line = br.readLine().trim();
                for(int y = 0; y < w; y++) {
                    board[x][y] = line.charAt(y);
                    if(board[x][y] == '@') {
                        start = new Loc(x, y);
                        board[x][y] = '.';
                    }
                }
            }

            sb.append(solution()).append('\n');
        }
        return sb.toString();
    }

    static int[][] fireBoard;
    static String solution() {
        propagationFire();

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[h][w];

        q.offer(new int[] {start.x, start.y, 0});
        visited[start.x][start.y] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int nextTime = cur[2] + 1;
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny)) {
                    return String.valueOf(nextTime);
                }
                if(visited[nx][ny] || fireBoard[nx][ny] <= nextTime || board[nx][ny] != EMPTY)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[] {nx, ny, nextTime});
            }

        }

        return "IMPOSSIBLE";
    }

    static void propagationFire() {
        fires = new ArrayDeque<>();
        fireBoard = new int[h][w];
        int time = 0;
        boolean[][] visited = new boolean[h][w];
        for(int x = 0; x < h; x++) {
            Arrays.fill(fireBoard[x], Integer.MAX_VALUE);
            for(int y = 0; y < w; y++) {
                if(board[x][y] == FIRE) {
                    fires.offer(new Loc(x, y));
                    visited[x][y] = true;
                    fireBoard[x][y] = time;
                }
            }
        }

        while(!fires.isEmpty()) {
            ++time;
            Queue<Loc> temp = new ArrayDeque<>();
            while(!fires.isEmpty()) {
                Loc cur = fires.poll();
                for(int dir = 0; dir < 4; dir++) {
                    int nx = cur.x + dx[dir];
                    int ny = cur.y + dy[dir];
                    if(isNotBoard(nx, ny) || board[nx][ny] != EMPTY || visited[nx][ny])
                        continue;
                    fireBoard[nx][ny] = time;
                    visited[nx][ny] = true;
                    temp.offer(new Loc(nx, ny));
                }
            }
            fires = temp;
        }
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= h || y >= w;
    }
}
