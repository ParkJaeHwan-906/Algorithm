package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 계단오르기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int MOD = 10_007;

    static int init(BufferedReader br) throws IOException {
        int n = Integer.parseInt(br.readLine().trim());
        return solution(n);
    }

    static int solution(int n) {
        int[] stairs = new int[n + 1];
        stairs[0] = 1;
        for(int i = 2; i <= n; i++) {
            int prevTwoStair = i - 2;
            if(prevTwoStair >= 0) {
                stairs[i] = (stairs[i] + stairs[prevTwoStair]) % MOD;
            }
            int prevThreeStair = i - 3;
            if(prevThreeStair >= 0) {
                stairs[i] = (stairs[i] + stairs[prevThreeStair]) % MOD;
            }
        }
        return stairs[n];
    }
}
