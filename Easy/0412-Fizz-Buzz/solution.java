// ═══════════════════════════════════════════════════════
//  Problem  : 0412. Fizz Buzz
//  URL      : https://leetcode.com/problems/fizz-buzz/
//  Difficulty : Easy
//  Language : Java
//  Runtime  : 0 ms
//  Memory   : 42 MB
//  Solved   : December 20, 2026
// ═══════════════════════════════════════════════════════

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> ls= new ArrayList<>();

        int i = 1 ;
        while(i<=n){
            if(i%3==0&& i%5==0)ls.add("Fizz");
            else if(i%3==0)ls.add("Fizz");
            else if(i%5==0)ls.add("Buzz");
            else ls.add(String.valueOf(i));

            i++;
        }
        return ls;
    }
}