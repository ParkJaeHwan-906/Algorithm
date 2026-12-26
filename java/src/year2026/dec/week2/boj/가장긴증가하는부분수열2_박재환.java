package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 가장긴증가하는부분수열2_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static int[] arr;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());
        arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            arr[i] = Integer.parseInt(st.nextToken());
        return solution();
    }

    static int solution() {
        List<Integer> lis = new ArrayList<>();
        for(int num : arr) {
            int insertIdx = findInsertIdx(num, lis);
            if(insertIdx == lis.size())
                lis.add(num);
            else
                lis.set(insertIdx, num);
        }
        return lis.size();
    }

    static int findInsertIdx(int target, List<Integer> list) {
        // target 이상의 가장 작은 값
        int l = 0, r = list.size();
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(list.get(mid) >= target)         // target 이상 (True) -> 더 작은 값이 있는지 확인
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }
}
