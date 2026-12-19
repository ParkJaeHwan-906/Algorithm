package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 세용액_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static long[] arr;
    static String init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());

        arr = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            arr[i] = Long.parseLong(st.nextToken());

        return solution();
    }

    static String solution() {
        Arrays.sort(arr);           // 오름차순 정렬

        long minSum = Long.MAX_VALUE;
        String result = "";
        for(int i = 0; i < n - 2; i++) {
            for(int j = i + 1; j < n - 1; j++) {
                long sum = arr[i] + arr[j];
                int kIdx = findBestIdx(j + 1, -sum);

                if(kIdx < n) {
                    long sum1 = getSum(i, j, kIdx);
                    if (sum1 == 0) {
                        return String.format("%d %d %d", arr[i], arr[j], arr[kIdx]);
                    }

                    if (Math.abs(0 - sum1) < minSum) {
                        minSum = Math.abs(0 - sum1);
                        result = String.format("%d %d %d", arr[i], arr[j], arr[kIdx]);
                    }
                }

                if(kIdx - 1 != j) {
                    long sum2 = getSum(i, j, kIdx - 1);
                    if(sum2 == 0) {
                        return String.format("%d %d %d", arr[i], arr[j], arr[kIdx - 1]);
                    }

                    if(Math.abs(0 - sum2) < minSum) {
                        minSum = Math.abs(0 - sum2);
                        result = String.format("%d %d %d", arr[i], arr[j], arr[kIdx - 1]);
                    }
                }
            }
        }

        return result;
    }

    static int findBestIdx(int startIdx, long target) {
        int l = startIdx, r = n;
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(arr[mid] >= target) {    // 정답 후보 (target 이상의 첫번째 수)
                r = mid;                // -> 더 작은 후보가 있는지 탐색
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    static long getSum(int i, int j, int k) {
        return arr[i] + arr[j] + arr[k];
    }
}
