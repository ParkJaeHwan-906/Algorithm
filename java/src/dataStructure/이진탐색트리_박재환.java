package dataStructure;

import java.util.*;
import java.lang.*;
import java.io.*;

public class 이진탐색트리_박재환 {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        System.out.println("빈 트리에서 5 검색: " + bst.search(5) + " (예상: false)");
        System.out.print("빈 트리 중위 순회: ");
        bst.printInOrder();

        int[] values = {5, 3, 7, 1, 4, 6, 8};
        for (int value : values) {
            bst.insert(value);
        }

        System.out.print("중위 순회: ");
        bst.printInOrder();
        System.out.println("예상 결과: 1 3 4 5 6 7 8");

        int[] searchValues = {5, 1, 8, 2, 9};
        for (int value : searchValues) {
            System.out.println(value + " 검색: " + bst.search(value));
        }
        System.out.println("예상 결과: true, true, true, false, false");
    }
}


// Binary Search Tree
// 왼쪽 자식은 부모보다 작고, 오른쪽 자식은 부모보다 큰 이진 트리입니다.
// 중복된 값은 없습니다.

class TreeNode {
    // value, left, right 를 포함해주세요
    // value 는 정수 입니다.
    // value 가 int type 을 벗어나는 값은 주어지지 않습니다.
    int value;
    TreeNode left, right;

    TreeNode(int value, TreeNode left, TreeNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}

class BinarySearchTree {

    TreeNode rootNode;

    BinarySearchTree() {
        this.rootNode = null;
    }

    public void insert(int value) {
        TreeNode node = new TreeNode(value, null, null);
        if(rootNode == null) {
            rootNode = node;
            return;
        }

        TreeNode cur = this.rootNode;
        while(cur != null) {
            if(cur.value > node.value) {    // 왼쪽
                if(cur.left == null) {
                    cur.left = node;
                    break;
                } else {
                    cur = cur.left;
                }
            } else if(cur.value < node.value) {   // 오른쪽
                if(cur.right == null) {
                    cur.right = node;
                    break;
                } else {
                    cur = cur.right;
                }
            }
        }
    }

    public boolean search(int value) {
        TreeNode cur = this.rootNode;
        while(cur != null) {
            if(cur.value == value) {
                return true;
            }
            else if(value > cur.value) {   // 오른쪽
                cur = cur.right;
            } else if(value < cur.value) {   // 왼쪽
                cur = cur.left;
            }
        }
        return false;
    }

    // 오름차순으로 출력
    public void printInOrder() {
        // 왼쪽 리프 -> 부모 -> 오른쪽 리프
        printInOrder(rootNode);
        System.out.println();
    }

    private void printInOrder(TreeNode cur) {
        if(cur == null)
            return;

        printInOrder(cur.left);
        System.out.print(cur.value + " ");
        printInOrder(cur.right);
    }

}
