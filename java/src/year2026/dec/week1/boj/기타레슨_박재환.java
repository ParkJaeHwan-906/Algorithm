package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 기타레슨_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static int[] lectures;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());               // 강의 수
        m = Integer.parseInt(st.nextToken());               // 블루레이 수

        lectures = new int[n];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            lectures[i] = Integer.parseInt(st.nextToken());

        return solution();
    }

    static int solution() {
        int result = Integer.MAX_VALUE;

        int l = getLecturesMax(), r = getLecturesSum();
        while(l <= r) {
            int mid = l + (r - l) / 2;
            if(canCompose(mid)) {
                result = Math.min(result, mid);
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }

    static boolean canCompose(int mid) {
        int accTime = 0;
        int count = 1;
        for(int i : lectures) {
            if(accTime + i > mid) {
                if(++count > m)
                    return false;
                accTime = i;
            } else {
                accTime += i;
            }
        }
        return true;
    }

    static int getLecturesSum() {
        int sum = 0;
        for(int i : lectures)
            sum += i;
        return sum;
    }

    static int getLecturesMax() {
        int max = 0;
        for(int i : lectures)
            max = Math.max(max, i);
        return max;
    }
}
