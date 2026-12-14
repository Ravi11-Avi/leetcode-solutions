// ═══════════════════════════════════════════════════════
//  Problem  : 0013. Roman to Integer
//  URL      : https://leetcode.com/problems/roman-to-integer/
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 41.8 MB
//  Solved   : December 15, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public int romanToInt(String s) {
        int num= 0;
        for (int i = 0 ;i < s.length(); i++){
            if (s.charAt(i)=='I')num+=1 ;
            if (s.charAt(i)=='V')num+=5 ;
            if (s.charAt(i)=='X')num+= 10;
            if (s.charAt(i)=='L')num+= 50;
            if (s.charAt(i)=='C')num+= 100;
            if (s.charAt(i)=='D')num+= 500;
            if (s.charAt(i)=='M')num+= 1000;
            
            
        }
        return num;
    }
}