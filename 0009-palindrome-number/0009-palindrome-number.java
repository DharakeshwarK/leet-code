class Solution {
    public boolean isPalindrome(int x) {
        if(x<0 || x % 10 == 0 && x != 0){
            return false;
        }

        int ReversedNumber = 0;
        while (x > ReversedNumber){
            ReversedNumber = ReversedNumber * 10 + x % 10;
            x /= 10;
        }

        return x == ReversedNumber || x == ReversedNumber / 10;
    }
}