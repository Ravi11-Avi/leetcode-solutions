// ═══════════════════════════════════════════════════════
//  Problem  : 2255. Count Prefixes of a Given String
//  URL      : https://leetcode.com/problems/count-prefixes-of-a-given-string/
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 42.1 MB
//  Solved   : December 20, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public int countPrefixes(String[] words, String s) {
    
        int i =0;
        for(String ss : words)       
            if (s.startsWith(ss))i++;

        }
        return i;

        

    }
}