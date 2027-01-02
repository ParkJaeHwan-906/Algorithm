package year2026.dec.week3.boj;

import java.io.*;
import java.util.*;

public class 반복수열_플로이드탐지_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, p;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        p = Integer.parseInt(st.nextToken());
        return solution();
    }

    static int solution() {
        int slow = n;
        int fast = findCycleNum();

        int count = 0;
        while(slow != fast) {
            slow = next(slow);
            fast = next(fast);
            count++;
        }

        return count;
    }

    static int findCycleNum() {
        int slow = next(n);
        int fast = next(next(n));

        while(slow != fast) {
            slow = next(slow);
            fast = next(next(fast));
        }

        return slow;
    }

    static int next(int num) {
        String numStr = String.valueOf(num);
        int sum = 0;
        for(char c : numStr.toCharArray()) {
            int i = c - '0';
            sum += ((int) Math.pow(i, p));
        }
        return sum;
    }

    static int fast(int num) {
        int next = next(num);
        return next(next);
    }
}
