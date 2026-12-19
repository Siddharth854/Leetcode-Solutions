class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                // Stop early if we already passed s or hit a mismatch
                if (idx == n || s.charAt(idx) != word.charAt(i)) {
                    return false;
                }
                idx++;
            }
            // Valid only when s ends right at the boundary of a complete word
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}
