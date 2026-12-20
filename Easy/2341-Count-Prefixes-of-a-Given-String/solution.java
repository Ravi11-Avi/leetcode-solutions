// ═══════════════════════════════════════════════════════
//  Problem  : 2341. Count Prefixes of a Given String
//  URL      : https://leetcode.com/problems/count-prefixes-of-a-given-string/
//  Difficulty : Easy
//  Language : java
//  Solved   : December 20, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public int prefixCount(String[] words, String pref) {
        int c= 0;
        for(String ss :words)if(ss.startsWith(pref))c++;
        return c ;
        
    }
}