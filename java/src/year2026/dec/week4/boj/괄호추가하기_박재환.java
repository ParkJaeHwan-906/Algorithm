package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 괄호추가하기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final char PLUS = '+';
    static final char MINUS = '-';
    static final char MULTIPLE = '*';

    static int n;
    static String expression;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());
        expression = br.readLine().trim();
        return solution();
    }

    static int maxValue;
    static int solution() {
        // 연산자 : 홀수 id, 숫자 : 짝수 id
        maxValue = Integer.MIN_VALUE;
        addParentheses(1, new boolean[n]);
        return maxValue;
    }

    static void addParentheses(int id, boolean[] isGrouped) {
        if(id >= n) {       // 끝까지 탐색한 경우
            maxValue = Math.max(maxValue, getSum(isGrouped));
            return;
        }

        // 괄호 추가
        if(id == 1 || !isGrouped[id - 2]) {      // 직전에 괄호로 묶지 않은 경우 (중복 괄호 불가)
            isGrouped[id] = true;
            addParentheses(id + 2, isGrouped);
            isGrouped[id] = false;
        }

        // 괄호 추가 X
        addParentheses(id + 2, isGrouped);
    }

    static int getSum(boolean[] isGrouped) {
        Deque<Integer> numbers = new ArrayDeque<>();
        Deque<Character> expressions = new ArrayDeque<>();

        int id = 0;
        while (id < n) {
            if (id + 1 < n && isGrouped[id + 1]) {
                int left = convertToNumber(id);
                int right = convertToNumber(id + 2);
                char operator = expression.charAt(id + 1);
                numbers.offerLast(calculate(left, right, operator));
                id += 3;
            } else {
                numbers.offerLast(convertToNumber(id));
                id++;
            }

            if (id < n) {
                expressions.offerLast(expression.charAt(id));
                id++;
            }
        }

        int result = numbers.pollFirst();
        while (!expressions.isEmpty()) {
            char operator = expressions.pollFirst();
            int nextNumber = numbers.pollFirst();
            result = calculate(result, nextNumber, operator);
        }

        return result;
    }

    static int calculate(int left, int right, char operator) {
        if (operator == PLUS)
            return left + right;

        if (operator == MINUS)
            return left - right;

        return left * right;
    }

    static int convertToNumber(int id) {
        return expression.charAt(id) - '0';
    }
}
