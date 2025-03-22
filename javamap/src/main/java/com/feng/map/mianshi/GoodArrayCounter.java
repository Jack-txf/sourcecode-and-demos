package com.feng.map.mianshi;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/22
 */
import java.util.HashMap;
import java.util.Map;

public class GoodArrayCounter {
    public static int countGoodArrays(int[] p) {
        int n = p.length;
        int count = 0;
        for (int mid = 0; mid < n; mid++) {
            // 统计左右两侧小于和大于中间元素的数量
            Map<Integer, Integer> leftCount = new HashMap<>();
            leftCount.put(0, 1);
            int balance = 0;
            for (int i = mid - 1; i >= 0; i--) {
                if (p[i] < p[mid]) {
                    balance--;
                } else if (p[i] > p[mid]) {
                    balance++;
                }
                leftCount.put(balance, leftCount.getOrDefault(balance, 0) + 1);
            }

            balance = 0;
            for (int j = mid + 1; j < n; j++) {
                if (p[j] < p[mid]) {
                    balance--;
                } else if (p[j] > p[mid]) {
                    balance++;
                }
                // 如果右侧的 balance 和左侧的某个 balance 互为相反数，说明找到了一个好数组
                count += leftCount.getOrDefault(-balance, 0);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] p = {3, 2, 1, 4, 5};
        int result = countGoodArrays(p);
        System.out.println(result);
    }
}
