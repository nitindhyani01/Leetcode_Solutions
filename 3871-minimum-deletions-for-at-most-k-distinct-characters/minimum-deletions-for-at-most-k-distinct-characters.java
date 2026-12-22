class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int toRemove = distinct - k;
        int deletions = 0;

        for (int f : freq) {
            if (f > 0 && toRemove > 0) {
                deletions += f;
                toRemove--;
            }
        }
        return deletions;
    }
}