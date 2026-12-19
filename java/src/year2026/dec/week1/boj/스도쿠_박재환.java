package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 스도쿠_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static int[][] board;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        board = new int[9][9];
        for(int x = 0; x < 9; x++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int y = 0; y < 9; y++)
                board[x][y] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static class Loc {
        int x, y;
        Loc(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static String answer;
    static List<Loc> emptyLocs;
    static String solution() {
        findEmptyLocs();

        fillEmptyLocs(0);

        return answer;
    }

    static void findEmptyLocs() {
        emptyLocs = new ArrayList<>();
        for(int x = 0; x < 9; x++) {
            for(int y = 0; y < 9; y++) {
                if(board[x][y] == 0)
                    emptyLocs.add(new Loc(x,y));
            }
        }
    }

    static void fillEmptyLocs(int id) {
        if(answer != null)
            return;

        if(id == emptyLocs.size()) {
            if(isAvailable()) {
                StringBuilder sb = new StringBuilder();
                for(int x = 0; x < 9; x++) {
                    for (int y = 0; y < 9; y++)
                        sb.append(board[x][y]).append(' ');
                    sb.append('\n');
                }
                answer = sb.toString();
            }
            return;
        }

        Loc cur = emptyLocs.get(id);

        boolean[] row = new boolean[10];
        boolean[] col = new boolean[10];
        boolean[] box = new boolean[10];
        findExistsNumber(cur, row, col, box);

        for(int num = 1; num <= 9; num++) {
            if(row[num] || col[num] || box[num])
                continue;
            board[cur.x][cur.y] = num;
            fillEmptyLocs(id + 1);
            board[cur.x][cur.y] = 0;
        }
    }

    static void findExistsNumber(Loc cur, boolean[] row, boolean[] col, boolean[] box) {
        for(int dir = 0; dir < 4; dir++) {
            int x = cur.x;
            int y = cur.y;
            while(true) {
                int nx = x + dx[dir];
                int ny = y + dy[dir];

                if(isNotBoard(nx, ny))
                    break;

                if(dir == 1 || dir == 3)
                    col[board[nx][ny]] = true;
                else
                    row[board[nx][ny]] = true;

                x = nx;
                y = ny;
            }
        }

        int startX = (cur.x / 3) * 3;
        int startY = (cur.y / 3) * 3;
        for (int x = startX; x < startX + 3; x++) {
            for (int y = startY; y < startY + 3; y++) {
                box[board[x][y]] = true;
            }
        }

    }

    static boolean isAvailable() {
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                int x = i;
                int y = j;
                for(int dir = 0; dir < 4; dir++) {
                    boolean[] num = new boolean[10];
                    while(true) {
                        int nx = x + dx[dir];
                        int ny = y + dy[dir];

                        if(isNotBoard(nx, ny))
                            break;

                        if(num[board[nx][ny]])
                            return false;

                        num[board[nx][ny]] = true;

                        x = nx;
                        y = ny;
                    }
                }
            }
        }
        return true;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= 9 || y >= 9;
    }
}
