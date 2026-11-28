
class Solution {
    public int longestValidParentheses(String s) {
        int[] dp = new int[s.length()];
        int maxLen = 0;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == ')') {

                if (s.charAt(i - 1) == '(') {
                    dp[i] = 2 + (i >= 2 ? dp[i - 2] : 0);
                } 
                else {
                    int prev = dp[i - 1];
                    int openIndex = i - prev - 1;

                    if (openIndex >= 0 && s.charAt(openIndex) == '(') {
                        dp[i] = prev + 2 +
                                (openIndex >= 1 ? dp[openIndex - 1] : 0);
                    }
                }

                maxLen = Math.max(maxLen, dp[i]);
            }
        }

        return maxLen;
    }
}
