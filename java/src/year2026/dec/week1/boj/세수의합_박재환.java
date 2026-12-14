package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 세수의합_박재환 {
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
        for(int i = 0; i < n; i++)
            arr[i] = Integer.parseInt(br.readLine().trim());

        return solution();
    }

    static int solution() {
        Arrays.sort(arr);
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++)
                set.add((arr[i] + arr[j]));
        }

        for(int k = n - 1; k >= 0; k--) {
            for(int i = 0; i < n; i++)
                if(set.contains(arr[k] - arr[i]))
                    return arr[k];
        }

        return -1;
    }
}
