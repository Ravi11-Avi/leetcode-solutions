// ═══════════════════════════════════════════════════════
//  Problem  : 1844. Replace All Digits with Characters
//  URL      : https://leetcode.com/problems/replace-all-digits-with-characters/submissions/2217221250/?envType=daily-question&envId=2026-12-14
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 1 ms
//  Memory   : 42.1 MB
//  Solved   : December 15, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb =  new StringBuilder();

        for (int i = 0 ;i < s.length() ; i++){
            char curr =  s.charAt(i);
            if (i%2 ==0)sb.append(curr);
            else{
                int num = curr -'0';
                int nw =  s.charAt(i-1);
                sb.append((char)(num+nw));
            }
        }
        return sb.toString();
    }
}