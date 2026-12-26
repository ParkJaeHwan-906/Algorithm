package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 휴게소세우기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m, l;
    static int[] locs;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        l = Integer.parseInt(st.nextToken());

        locs = new int[n + 2];
        locs[0] = 0;
        locs[n + 1] = l;
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 1; i <= n; i++)
            locs[i] = Integer.parseInt(st.nextToken());
        return solution();
    }

    static int solution() {
        Arrays.sort(locs);

        int left = 1, right = l;
        int minDist = Integer.MAX_VALUE;
        while(left <= right) {
            int mid = left + (right - left) / 2;
            if(isPossible(mid)) {
                minDist = Math.min(minDist, mid);
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return minDist;
    }

    static boolean isPossible(int mid) {
        int prev = 0;
        int install = 0;
        for(int i = 1; i < n + 2; i++) {
            if(locs[i] - prev > mid) {
                while(locs[i] - prev > mid) {
                    prev += mid;
                    if(++install > m)
                        return false;
                }
            }
            prev = locs[i];
        }
        return true;
    }
}
