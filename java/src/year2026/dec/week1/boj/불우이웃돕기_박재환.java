package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 불우이웃돕기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static PriorityQueue<int[]> pq;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());

        pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        for(int i = 0; i < n; i++) {
            String line = br.readLine().trim();
            for(int j = 0; j < n; j++) {
                char c = line.charAt(j);
                if(c == '0')
                    continue;
                if(c >= 'a' && c <= 'z')
                    pq.offer(new int[] {i, j, (c - 'a') + 1});
                else if(c >= 'A' && c <= 'Z')
                    pq.offer(new int[] {i, j, (c - 'A') + 27});
            }
        }

        return solution();
    }

    static int[] parents;
    static int solution() {
        make();

        int donate = 0;
        int edge = 0;
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            if(union(cur[0], cur[1])) {
                edge++;
            } else {
                donate += cur[2];
            }
        }

        return edge == n - 1 ? donate : -1;
    }

    static void make() {
        parents = new int[n];
        for(int i = 0; i < n; i++)
            parents[i] = i;
    }

    static int find(int a) {
        if(parents[a] == a)
            return a;
        return parents[a] = find(parents[a]);
    }

    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if(rootA == rootB)
            return false;
        parents[rootA] = rootB;
        return true;
    }
}
