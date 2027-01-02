package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 로봇프로젝트_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int NANO = 10_000_000;

    static int x, n;
    static int[] lego;
    static Map<Integer, Integer> legoMap;

    static String init(BufferedReader br) throws IOException {
        StringBuilder result = new StringBuilder();

        String line;
        while ((line = br.readLine()) != null) {
            x = Integer.parseInt(line.trim());             // 구멍의 너비
            n = Integer.parseInt(br.readLine().trim());    // 레고 조각 수

            lego = new int[n];
            legoMap = new HashMap<>();
            for (int i = 0; i < n; i++) {
                int block = Integer.parseInt(br.readLine().trim());
                lego[i] = block;
                legoMap.put(block, legoMap.getOrDefault(block, 0) + 1);
            }

            result.append(solution()).append('\n');
        }

        return result.toString();
    }

    static class Result {
        int block1, block2;
        int diff;

        Result(int block1, int block2) {
            this.block1 = Math.min(block1, block2);
            this.block2 = Math.max(block1, block2);
            this.diff = Math.abs(block1 - block2);
        }

        @Override
        public String toString() {
            return String.format("yes %d %d", block1, block2);
        }
    }

    static String solution() {
        Result result = null;

        for (int block : lego) {
            int need = (x * NANO) - block;

            if (!legoMap.containsKey(need))
                continue;

            if (block == need && legoMap.get(need) < 2)
                continue;

            Result cand = new Result(block, need);
            if (result == null || result.diff < cand.diff)
                result = cand;
        }

        return result == null
                ? "danger" : result.toString();
    }
}