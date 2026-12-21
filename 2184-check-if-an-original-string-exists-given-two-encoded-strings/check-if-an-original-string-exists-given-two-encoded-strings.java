class Solution {
    private Boolean[][][] memo;
    private String s1;
    private String s2;
    private int n1;
    private int n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        if (i < n1 && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        } else if (j < n2 && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < n2) {
                res = dfs(i, j + 1, diff - 1);
            }
        } else {
            if (i < n1) {
                res = dfs(i + 1, j, diff + 1);
            }
        }
        return memo[i][j][diff + 1000] = res;
    }
}