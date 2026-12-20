// ═══════════════════════════════════════════════════════
//  Problem  : 1455. Check If a Word Occurs As a Prefix of Any Word in a Sentence
//  URL      : https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 42.1 MB
//  Solved   : December 20, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words =  sentence.split(" ");
        int c = 0;
        for(String s : words)if(s.startsWith(searchWord))c++;
        return c;
    }
}