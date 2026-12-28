class Solution {
    public int myAtoi(String s) {
        String ss = s.trim();
        int n = ss.length();
        long res = 0; // Use 'long' to safely catch 32-bit integer overflow
        boolean negative = false;

        for (int i = 0; i < n; i++) {
            char ch = ss.charAt(i);
            
            // Handle optional leading sign
            if (i == 0 && (ch == '-' || ch == '+')) {
                negative = (ch == '-'); // Only set true if '-'
                continue;
            }
            
            // Stop at the first non-digit character
            if (ch < '0' || ch > '9') {
                break;
            }
            
            res = (res * 10) + (ch - '0');
            
            
            if (!negative && res > Integer.MAX_VALUE) 
                return Integer.MAX_VALUE;
            
            if (negative && -res < Integer.MIN_VALUE) 
                return Integer.MIN_VALUE;
        }

        return (int) (negative ? -res : res);
    }
}