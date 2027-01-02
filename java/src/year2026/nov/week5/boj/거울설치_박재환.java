package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 거울설치_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE / 2;
    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static class Loc {
        int x, y;
        Loc(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean equals(int x, int y) {
            return x == this.x && y == this.y;
        }
    }

    static int n;
    static char[][] board;
    static Loc start, end;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());
        board = new char[n][n];
        for(int x = 0; x < n; x++) {
            String line = br.readLine().trim();
            for(int y = 0; y < n; y++) {
                board[x][y] = line.charAt(y);
                if(board[x][y] == '#') {
                    if(start == null)
                        start = new Loc(x, y);
                    else
                        end = new Loc(x, y);
                }
            }
        }
        return solution();
    }

    static int solution() {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[3], b[3]));
        int[][][] cost = new int[n][n][4];
        for(int x = 0; x < n; x++)
            for(int y = 0; y < n; y++)
                Arrays.fill(cost[x][y], INF);

        for(int dir = 0; dir < 4; dir++) {
            int nx = start.x + dx[dir];
            int ny = start.y + dy[dir];
            if(isNotBoard(nx, ny) || board[nx][ny] == '*')
                continue;
            pq.offer(new int[] {start.x, start.y, dir, 0});
            cost[start.x][start.y][dir] = 0;
        }



        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            int x = cur[0];
            int y = cur[1];
            int dir = cur[2];
            int accCost = cur[3];

            if(cost[x][y][dir] < accCost)
                continue;

            if(board[x][y] == '!') {            // 거울 설치 가능
                int nx = x + dx[(dir + 1) % 4];
                int ny = y + dy[(dir + 1) % 4];
                if(!isNotBoard(nx, ny) && board[nx][ny] != '*') {
                    if (cost[nx][ny][(dir + 1) % 4] > accCost + 1) {
                        cost[nx][ny][(dir + 1) % 4] = accCost + 1;
                        pq.offer(new int[]{nx, ny, (dir + 1) % 4, accCost + 1});
                    }
                }
                nx = x + dx[(dir - 1 + 4) % 4];
                ny = y + dy[(dir - 1 + 4) % 4];
                if(!isNotBoard(nx, ny) && board[nx][ny] != '*') {
                    if (cost[nx][ny][(dir - 1 + 4) % 4] > accCost + 1) {
                        cost[nx][ny][(dir - 1 + 4) % 4] = accCost + 1;
                        pq.offer(new int[]{nx, ny, (dir - 1 + 4) % 4, accCost + 1});
                    }
                }
            }

            // 거울 설치 X
            int nx = x + dx[dir];
            int ny = y + dy[dir];
            if(isNotBoard(nx, ny) || board[nx][ny] == '*')
                continue;
            if(cost[nx][ny][dir] > accCost) {
                cost[nx][ny][dir] = accCost;
                pq.offer(new int[] {nx, ny, dir, accCost});
            }
        }

        int minCost = INF;
        for(int dir = 0; dir < 4; dir++) {
            minCost = Math.min(minCost, cost[end.x][end.y][dir]);
        }
        return minCost;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
