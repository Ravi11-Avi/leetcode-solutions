// ═══════════════════════════════════════════════════════
//  Problem  : 1961. Check If String Is a Prefix of Array
//  URL      : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/?envType=daily-question&envId=2026-12-19
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 42.1 MB
//  Solved   : December 20, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb =  new StringBuilder();

        for(String l : words){
            if(sb.length()< s.length())sb.append(l);
            if(sb.length()== s.length()){
                if (sb.toString()== s)return true ;
                else return false ; 
            }
            
        }
        return false;

    }
}