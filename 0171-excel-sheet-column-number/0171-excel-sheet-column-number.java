class Solution {
    public int titleToNumber(String c) {
        int sum = 0;
        long x = 1;
        for (int i = c.length() - 1; i >= 0; i--) {
            sum = (int) (sum + (c.charAt(i) - 64) * x);
            x = x * 26;
        }
        return sum;
    }
}