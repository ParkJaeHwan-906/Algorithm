package year2026.dec.week3.programmers.뒤에있는큰수찾기_박재환;

import java.util.*;

public class 뒤에있는큰수찾기_박재환 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(java.util.Arrays.toString(solution.solution(new int[]{2, 3, 3, 5})));
        System.out.println(java.util.Arrays.toString(solution.solution(new int[]{9, 1, 5, 3, 6, 2})));
    }
}

class Solution {

    class Element {
        int idx;
        int number;

        Element(int idx, int number) {
            this.idx = idx;
            this.number = number;
        }
    }

    public int[] solution(int[] numbers) {
        int[] resultArr = new int[numbers.length];

        Deque<Element> right = new ArrayDeque<>();
        for(int idx = 0; idx < numbers.length; idx++) {
            while(!right.isEmpty() && numbers[idx] > right.peek().number) {
                resultArr[right.pop().idx] = numbers[idx];
            }

            right.push(new Element(idx, numbers[idx]));
        }

        for(int i = 0; i < numbers.length; i++) {
            if(resultArr[i] == 0)
                resultArr[i] = -1;
        }

        return resultArr;
    }
}