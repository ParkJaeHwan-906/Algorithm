package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 먹을것인가먹힐것인가_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static int[] groupA, groupB;
    static String init(BufferedReader br) throws IOException {
        StringBuilder result = new StringBuilder();

        StringTokenizer st;
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());

            groupA = new int[n];
            st = new StringTokenizer(br.readLine().trim());
            for(int i = 0; i < n; i++)
                groupA[i] = Integer.parseInt(st.nextToken());

            groupB = new int[m];
            st = new StringTokenizer(br.readLine().trim());
            for(int i = 0; i < m; i++)
                groupB[i] = Integer.parseInt(st.nextToken());

            result.append(solution()).append('\n');
        }

        return result.toString();
    }

    static int solution() {
        Arrays.sort(groupB);

        int caseCount = 0;
        for(int a : groupA) {
            int id = findIdx(a);
            caseCount += id;
        }
        return caseCount;
    }

    static int findIdx(int num) {
        // num 보다 작은 가장 오른쪽 수
        int l = 0, r = groupB.length;
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(groupB[mid] < num)
                l = mid + 1;
            else
                r = mid;
        }
        return l;
    }
}
