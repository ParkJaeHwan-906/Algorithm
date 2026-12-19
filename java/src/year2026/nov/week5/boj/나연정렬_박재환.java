package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 나연정렬_박재환 {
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
        List<Integer> groups = new ArrayList<>();

        for(int i = n - 1; i >= 0; i--) {
            int cur = arr[i];
            int loc = findLoc(groups, cur);
            if(loc == groups.size()) {
                groups.add(cur);
            } else {
                groups.set(loc, cur);
            }
        }

        return groups.size();
    }

    static int findLoc(List<Integer> list, int target) {
        int l = 0, r = list.size();
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(target >= list.get(mid))
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }
}
