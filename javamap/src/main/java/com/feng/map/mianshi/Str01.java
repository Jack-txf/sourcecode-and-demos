package com.feng.map.mianshi;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/22
 */
public class Str01 {
    static Character[] c = new Character[]{'A','H','I','M','O','T','U','V','W','X','Y'};
    static Set<String> strings = new HashSet<>();
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        int ans = 0;
        for ( int i = 0; i < str.length(); ++i ) {
            for ( int j = i+1; j < str.length(); ++j ) {
                ans += isMirror(str.substring(i, j+1)) ? 1 : 0;
            }
        }
        System.out.println(ans);
        in.close();
    }

    public static boolean isMirror( String s ) {
        boolean add = strings.add(s);
        if ( !add ) return false;
        int i, j;
        for ( i = 0, j = s.length()-1; i <= j && s.charAt(i) == s.charAt(j); ++i, --j) {
            boolean sign = false;
            for ( int k = 0; k < c.length; ++k ) {
                if (s.charAt(i) == c[k] && s.charAt(j) == c[k]) {
                    sign = true;
                }
            }
            if (!sign) return false;
        }
        return i > j;
    }
}
/*
AHHAMTT
 */
