class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }    
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canReplace[sub.charAt(j)][s.charAt(i + j)]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
}