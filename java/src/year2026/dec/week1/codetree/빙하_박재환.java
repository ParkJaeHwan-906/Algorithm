package year2026.dec.week1.codetree;

import java.util.*;
import java.io.*;

public class 빙하_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static final int ICE = 1;
    static final int WATER = 0;

    static int n, m;
    static int[][] board;
    static int iceCount;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][m];
        iceCount = 0;
        for(int x = 0; x < n; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < m; y++) {
                board[x][y] = Integer.parseInt(st.nextToken());
                if(board[x][y] == ICE)
                    iceCount++;
            }
        }

        return solution();
    }

    static class Loc {
        int x, y;

        Loc(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean equals(Object o) {
            if(this == o)
                return true;
            if(!(o instanceof Loc))
                return false;
            Loc loc = (Loc) o;
            return x == loc.x && y == loc.y;
        }

        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    static String solution() {
        int time = 0;
        int lastMeltCount = 0;
        while(iceCount > 0) {
            time++;
            Set<Loc> outerWaterLocs = findOuterWaterLocs();
            lastMeltCount = melting(outerWaterLocs);
        }
        return String.format("%d %d", time, lastMeltCount);
    }

    static Set<Loc> findOuterWaterLocs() {
        Set<Loc> outerWaterLocs = new HashSet<>();
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(x == 0 || y == 0 || x == n - 1 || y == m - 1) {
                    if(outerWaterLocs.contains(new Loc(x, y)))
                        continue;
                    findAdjOuterWaterLocs(outerWaterLocs, x, y);
                }
            }
        }
        return outerWaterLocs;
    }

    static void findAdjOuterWaterLocs(Set<Loc> outerWaterLocs, int x, int y) {
        Queue<Loc> q = new ArrayDeque<>();

        outerWaterLocs.add(new Loc(x, y));
        q.offer(new Loc(x, y));

        while(!q.isEmpty()) {
            Loc loc = q.poll();
            for(int dir = 0; dir < 4; dir++) {
                int nx = loc.x + dx[dir];
                int ny = loc.y + dy[dir];
                if(isNotBoard(nx, ny) || board[nx][ny] == ICE || outerWaterLocs.contains(new Loc(nx, ny)))
                    continue;
                outerWaterLocs.add(new Loc(nx, ny));
                q.offer(new Loc(nx, ny));
            }
        }
    }

    static int melting(Set<Loc> outerWaterLocs) {
        int meltCount = 0;
        for(Loc loc : outerWaterLocs) {
            for(int dir = 0; dir < 4; dir++) {
                int nx = loc.x + dx[dir];
                int ny = loc.y + dy[dir];
                if(isNotBoard(nx, ny) || board[nx][ny] == WATER)
                    continue;
                if(--board[nx][ny] == WATER) {
                    meltCount++;
                    iceCount--;
                }
            }
        }
        return meltCount;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= m;
    }
}
