package com.feng.map.mianshi;

import java.util.Scanner;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/22
 */
public class Q2 {
    static int t, n;
    static int[] nums = new int[10005];
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        t = in.nextInt(); in.nextLine();
        while ( t-- > 0 ) {
            n = in.nextInt(); in.nextLine();
            int ans = n;
            for( int i = 1; i <= n; ++i ) {
                nums[i] = in.nextInt();
            }in.nextLine();

            for ( int i = 2; i < n; ++i ) {
                int l = i-1, r = i+1;
                int num = nums[i];
                // 分情况  大 num 小
                if ( nums[l] > num && num > nums[r] ) {
                    while ( l >= 1 && r <= n ) {
                        if ( nums[l] > num && num > nums[r] ) {
                            ++ans;
                            --l; ++r;
                        } else {
                            break;
                        }
                    }
                }
                // 小 num 大
                else if ( nums[l] < num && num < nums[r] ) {
                    while ( l >= 1 && r <= n ) {
                        if ( nums[l] < num && num < nums[r] ) {
                            ++ans;
                            --l; ++r;
                        } else {
                            break;
                        }
                    }
                }
            }
            System.out.println(ans);
        }
        in.close();
    }
}
