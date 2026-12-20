package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 선분위의점_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static int[] points;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());           // 점 개수
        m = Integer.parseInt(st.nextToken());           // 선분 개수

        points = new int[n];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++) {
            points[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(points);

        StringBuilder result = new StringBuilder();
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            result.append(solution(l, r)).append('\n');
        }

        return result.toString();
    }

    static int solution(int l, int r) {
        return findRightIdx(r) - findLeftIdx(l) + 1;
    }

    static int findLeftIdx(int target) {
        // target 이상의 가장 작은 수
        int l = 0, r = n;
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(points[mid] >= target)       // points[mid] 가 target 보다 크거나 같다 -> 정답 후보
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }

    static int findRightIdx(int target) {
        // target 이하의 가장 큰 수
        int l = 0, r = n;
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(points[mid] <= target)       // 해당 조건이 처음으로 커지는 곳을 찾음 (target을 초과하는 첫 번째 위치)
                l = mid + 1;
            else
                r = mid;
        }
        return l - 1;
    }
}
