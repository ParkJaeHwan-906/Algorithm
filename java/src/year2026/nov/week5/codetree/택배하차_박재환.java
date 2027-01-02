package year2026.nov.week5.codetree;

import java.util.*;
import java.io.*;

public class 택배하차_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    static class Post {
        int id;
        int h, w;
        int inputCol;
        Post(int id, int h, int w, int inputCol) {
            this.id = id;
            this.h = h;
            this.w = w;
            this.inputCol = inputCol;
        }
    }

    static int n, m;
    static Queue<Post> posts;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        posts = new ArrayDeque<>();
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int id = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int inputCol = Integer.parseInt(st.nextToken()) - 1;
            posts.add(new Post(id, h, w, inputCol));
        }

        return solution();
    }

    static int[][] board;
    static Set<Integer> removed;
    static String solution() {
        removed = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        while(removed.size() < m) {
            dropPosts();
            sb.append(peekLeft()).append('\n');
            if(removed.size() == m)
                break;
            dropPosts();
            sb.append(peekRight()).append('\n');
        }

        return sb.toString();
    }

    static void dropPosts() {
        board = new int[n][n];
        Queue<Post> temp = new ArrayDeque<>();
        while(!posts.isEmpty()) {
            Post p = posts.poll();
            if(removed.contains(p.id))
                continue;
            dropPost(p);
            temp.add(p);
        }
        posts = temp;
    }

    static void dropPost(Post p) {
        int inputRow = -1;
        for(int x = 0; x < n; x++) {
            boolean canDrop = true;
            for(int y = p.inputCol; y < (p.inputCol + p.w); y++) {
                if(board[x][y] == 0)
                    continue;
                canDrop = false;
                break;
            }
            if(canDrop)
                inputRow = x;
            else
                break;
        }

        for(int x = inputRow; x > (inputRow - p.h); x--) {
            for(int y = p.inputCol; y < (p.inputCol + p.w); y++)
                board[x][y] = p.id;
        }
    }

    static int peekLeft() {
        boolean[][] visited = new boolean[n][n];
        int removeTarget = Integer.MAX_VALUE;
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                if(board[x][y] == 0 || visited[x][y])
                    continue;
                int[] height = findPostArea(x, y, visited);
                if(isAvailable(height[0], height[1], y, -1)) {
                    removeTarget = Math.min(removeTarget, board[x][y]);
                }
            }
        }
        removed.add(removeTarget);
        return removeTarget;
    }

    static int peekRight() {
        boolean[][] visited = new boolean[n][n];
        int removeTarget = Integer.MAX_VALUE;
        for(int x = 0; x < n; x++) {
            for(int y = n - 1; y >= 0; y--) {
                if(board[x][y] == 0 || visited[x][y])
                    continue;
                int[] height = findPostArea(x, y, visited);
                if(isAvailable(height[0], height[1], y, 1)) {
                    removeTarget = Math.min(removeTarget, board[x][y]);
                }
            }
        }
        removed.add(removeTarget);
        return removeTarget;
    }

    static int[] findPostArea(int x, int y, boolean[][] visited) {
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] {x, y});
        visited[x][y] = true;

        int pId = board[x][y];
        int x1 = x, x2 = x;
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            x1 = Math.min(x1, cur[0]);
            x2 = Math.max(x2, cur[0]);
            for(int dir = 0; dir < 4; dir++) {
                int nx = cur[0] + dx[dir];
                int ny = cur[1] + dy[dir];
                if(isNotBoard(nx, ny) || visited[nx][ny] || board[nx][ny] != pId)
                    continue;
                visited[nx][ny] = true;
                q.offer(new int[] {nx, ny});
            }
        }

        return new int[] {x1, x2};
    }

    static boolean isAvailable(int x1, int x2, int startY, int dir) {
        for(int x = x1; x <= x2; x++) {
            int y = startY + dir;
            while(!isNotBoard(x, y)) {
                if(board[x][y] != 0)
                    return false;
                y += dir;
            }
        }
        return true;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }
}
