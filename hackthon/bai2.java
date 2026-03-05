package hackthon;

import java.util.*;

public class bai2 {
    public static void main(String[] args) {
        // Nhập chuối từ ban phím
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi:");
        String str = sc.nextLine();
        String[] words = str.toLowerCase().split("\\s+");
        // Triển khai dùng Map
        Map<String, Integer> map = new HashMap<>();
        // Đếm số lần xuất hiện
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        // Sắp xếp A-Z
        TreeMap<String, Integer> sortedMap = new TreeMap<>(map);
        System.out.println("Sắp xếp từ A-z:");
        // Tìm từ xuất hiện nhiều nhất
        String maxWord = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxWord = entry.getKey();
            }
        }
        System.out.println( maxWord + " xuất hiện nhiều nhất: " +  maxCount + " lần");
    }
}