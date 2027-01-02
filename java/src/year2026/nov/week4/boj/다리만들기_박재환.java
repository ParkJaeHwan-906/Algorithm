package year2026.nov.week4.boj;

import java.util.*;
import java.io.*;

public class 다리만들기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE;
    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int n;
    static int[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        n = Integer.parseInt(br.readLine().trim());

        board = new int[n][n];
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < n; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());
            }
        }

        return solution();
    }

    static int solution() {
        int minRoute = INF;

        int islandId = 0;
        int[][] islandBoard = new int[n][n];
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(board[x][y] == 0 || islandBoard[x][y] != 0)
                    continue;
                List<int[]> boarder = findIsland(x, y, islandBoard, ++islandId);
                minRoute = Math.min(minRoute, findMinRoute(boarder, islandBoard, islandId));
            }
        }

        return minRoute == INF ? -1 : minRoute;
    }

    static int findMinRoute(List<int[]> boarder, int[][] islandBoard, int islandId) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];
        for(int[] loc : boarder) {
            q.offer(new int[]{loc[0], loc[1], 0});
            visited[loc[0]][loc[1]] = true;
        }

        int minRoute = INF;
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(islandBoard[cur[0]][cur[1]] != islandId
                && board[cur[0]][cur[1]] == 1) {
                minRoute = cur[2] - 1;
                break;
            }

            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny) || visited[nx][ny] || islandBoard[nx][ny] == islandId)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny, cur[2] + 1});
            }
        }
        return minRoute;
    }

    static List<int[]> findIsland(int startX, int startY, int[][] islandBoard, int islandId) {
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] {startX, startY});
        islandBoard[startX][startY] = islandId;

        List<int[]> boarder = new ArrayList<>();
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(isBoarder(cur[0], cur[1]))
                boarder.add(new int[] {cur[0], cur[1]});
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny))
                    continue;
                if(board[nx][ny] == 0)
                    continue;
                if(islandBoard[nx][ny] == islandId)
                    continue;
                islandBoard[nx][ny] = islandId;
                q.offer(new int[] {nx, ny});
            }
        }
        return boarder;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }

    static boolean isBoarder(int x, int y) {
        int count = 0;
        for(int dir = 0; dir < 4; dir++) {
            int nx = x + dx[dir];
            int ny = y + dy[dir];
            if(isNotBoard(nx, ny) || board[nx][ny] == 1) {
                if(++count == 4)
                    return false;
            }
        }
        return true;
    }
}
