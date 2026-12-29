package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 사냥꾼_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int m, n, l;
    static int[] ranges;
    static int[][] animals;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        m = Integer.parseInt(st.nextToken());       // 사대의 수
        n = Integer.parseInt(st.nextToken());       // 동물의 수
        l = Integer.parseInt(st.nextToken());       // 사정 거리

        ranges = new int[m];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < m; i++)
            ranges[i] = Integer.parseInt(st.nextToken());

        animals = new int[n][2];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            animals[i][0] = Integer.parseInt(st.nextToken());
            animals[i][1] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static int solution() {
        Arrays.sort(ranges);                // 사대를 오름차순으로 정렬

        int count = 0;
        for(int[] animal : animals) {
            if(canHunt(animal))
                count++;
        }
        return count;
    }

    static boolean canHunt(int[] animal) {
        int nearestRangeId = findNearestRange(animal[0]);
        if(nearestRangeId == 0)
            return isAvailable(animal, nearestRangeId);
        if(nearestRangeId == m)
            return isAvailable(animal, nearestRangeId - 1);
        return isAvailable(animal, nearestRangeId) || isAvailable(animal, nearestRangeId - 1);
    }

    static int findNearestRange(int standard) {
        int l = 0, r = m;
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(ranges[mid] >= standard) {       // 조건 만족 ( standard 이상인 수 ) -> 더 작은 위치에 있는지 확인
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    static boolean isAvailable(int[] animal, int nearestRangeId) {
        return l >= Math.abs(animal[0] - ranges[nearestRangeId]) + animal[1];
    }
}
