package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 내선물을받아줘_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int N = 0;
    static final int S = 1;
    static final int W = 2;
    static final int E = 3;

    static final int[] dx = {-1, 1, 0, 0};
    static final int[] dy = {0, 0, -1, 1};

    static int n, m;
    static int[][] board;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][m];
        for(int x = 0; x < n; x++) {
            String line = br.readLine().trim();
            for(int y = 0; y < m; y++) {
                char c = line.charAt(y);
                if(c == 'N')
                    board[x][y] = N;
                else if(c == 'S')
                    board[x][y] = S;
                else if(c == 'W')
                    board[x][y] = W;
                else if(c == 'E')
                    board[x][y] = E;
            }
        }

        return solution();
    }

    static int cycleCount;
    static int solution() {
        cycleCount = 0;
        int[][] visited = new int[n][m];
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(visited[x][y] == 2)          // 이미 탐색이 끝난 경우
                    continue;
                findRoute(x, y, visited);
            }
        }
        return cycleCount;
    }

    static void findRoute(int sx, int sy, int[][] visited) {
        Deque<int[]> stack = new ArrayDeque<>();

        visited[sx][sy] = 1;
        stack.push(new int[]{sx, sy});

        List<int[]> processedLocations = new ArrayList<>();
        while(!stack.isEmpty()) {
            int[] cur = stack.pop();
            processedLocations.add(cur);
            int x = cur[0];
            int y = cur[1];
            int dir = board[x][y];

            int nextX = x + dx[dir];
            int nextY = y + dy[dir];

            if(visited[nextX][nextY] == 2)
                continue;

            if(visited[nextX][nextY] == 1) {        // 사이클 존재
                cycleCount++;
                break;
            }

            stack.push(new int[]{nextX, nextY});
            visited[nextX][nextY] = 1;
        }

        for(int[] loc : processedLocations)
            visited[loc[0]][loc[1]] = 2;
    }
}
