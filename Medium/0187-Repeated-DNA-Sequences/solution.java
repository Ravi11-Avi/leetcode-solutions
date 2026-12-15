// ═══════════════════════════════════════════════════════
//  Problem  : 0187. Repeated DNA Sequences
//  URL      : https://leetcode.com/problems/repeated-dna-sequences/
//  Difficulty : Medium
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 41.9 MB
//  Solved   : December 16, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String>  seen =  new HashSet<>();
        HashSet<String> newn =  new HashSet<>();
        int l =  0 ; 
        for (int  r = 10 ; r <= s.length(); r++, l++){
            String curr =  s.substring(l,r);
            if (!seen.add(curr)){
                newn.add(curr);
            }
            
        }
        return new ArrayList<>(newn);


    }
}