package year2026.dec.week2.ngv;

import java.util.*;
import java.io.*;

public class 징검다리2_박재환 {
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
        int[] lis = getLis();
        int[] lds = getLds();
        return getLongestPath(lis, lds);
    }

    static int[] getLis() {
        List<Integer> lis = new ArrayList<>();      // 증가
        int[] lisHistory = new int[n];
        for(int i = 0; i < n; i++) {
            int num = arr[i];
            int insertIdxLis = findInsertIdxLis(num, lis);
            if(insertIdxLis == lis.size()) {
                lis.add(num);
                lisHistory[i] = lis.size();
            } else {
                lis.set(insertIdxLis, num);
                lisHistory[i] = insertIdxLis + 1;
            }
        }
        return lisHistory;
    }

    static int[] getLds() {
        int[] ldsArr = new int[n];
        for(int i = 0; i < n; i++) {
            ldsArr[i] = arr[(n - 1) - i];
        }

        List<Integer> lds = new ArrayList<>();      // 감소
        int[] ldsHistory = new int[n];

        for(int i = 0; i < n; i++) {
            int num = ldsArr[i];
            int insertIdxLds = findInsertIdxLis(num, lds);
            if(insertIdxLds == lds.size()) {
                lds.add(num);
                ldsHistory[i] = lds.size();
            } else {
                lds.set(insertIdxLds, num);
                ldsHistory[i] = insertIdxLds + 1;
            }
        }

        return ldsHistory;
    }

    static int getLongestPath(int[] lis, int[] lds) {
        int maxLen = 0;
        for(int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, lis[i] + lds[(n - 1) - i] - 1);
        }
        return maxLen;
    }

    static int findInsertIdxLis(int num, List<Integer> list) {
        // num 이상인 왼쪽 수
        int l = 0, r = list.size();
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(list.get(mid) >= num)        // 참 -> 더 작은 수가 있는지 확인
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }
}
