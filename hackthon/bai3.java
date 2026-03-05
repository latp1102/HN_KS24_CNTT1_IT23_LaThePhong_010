package hackthon;

import java.util.Scanner;
import java.util.Stack;

public class bai3 {
    public static void main(String[] args) {
        // Nhập chuỗi từ bàn phím
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String str = sc.nextLine();
        // Triển khai theo stack
        Stack<Character> stack = new Stack<>();
        // Mang ký tự vào stack
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        // Dùng để kiểm tra kiểm
        boolean isPalindrome = true;
        // So sánh với chuỗi ban đầu
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome) {
            System.out.println("Chuỗi đối xứng");
        } else {
            System.out.println("Không phải chuỗi đối xứng");
        }
    }
}