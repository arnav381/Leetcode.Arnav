class Solution {
    public boolean checkZeroOnes(String s) {

        int count = 1;
        int one = 0;
        int zero = 0;

        if (s.charAt(0) == '1') {
            one = 1;
        }
        else {
            zero = 1;
        }

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            }
            else {
                count = 1;
            }

            if (s.charAt(i) == '1') {
                one = Math.max(one, count);
            }
            else {
                zero = Math.max(zero, count);
            }
        }

        return one > zero;
    }
}