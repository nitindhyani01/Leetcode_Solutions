class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        for (int i = 0; i < 26; i++) {
            lastPos[i] = -1;
        }

        long total = 0;
        long cur = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - lastPos[c];
            total += cur;
            lastPos[c] = i;
        }
        return total;
    }
}