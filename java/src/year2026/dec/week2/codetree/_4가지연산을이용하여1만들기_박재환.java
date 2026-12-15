package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class _4가지연산을이용하여1만들기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());
        return solution();
    }

    static int solution() {
        Set<Integer> duplicated = new HashSet<>();
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] {n, 0});
        duplicated.add(n);

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(cur[0] == 1) {
                return cur[1];
            }

            if(duplicated.add(cur[0] + 1)) {
                q.offer(new int[] {cur[0] + 1, cur[1] + 1});
            }
            if(duplicated.add(cur[0] - 1)) {
                q.offer(new int[] {cur[0] - 1, cur[1] + 1});
            }
            if(cur[0] % 2 == 0 && duplicated.add(cur[0] / 2)) {
                q.offer(new int[] {cur[0] / 2, cur[1] + 1});
            }
            if(cur[0] % 3 == 0 && duplicated.add(cur[0] / 3)) {
                q.offer(new int[] {cur[0] / 3, cur[1] + 1});
            }
        }

        return -1;
    }
}
