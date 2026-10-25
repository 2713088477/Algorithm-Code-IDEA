package ZuoVideo67;

import java.util.Arrays;

//测试链接: https://leetcode.cn/problems/longest-palindromic-subsequence/description/
public class Code04_LongestPalindromicSubsequence {

    //1.暴力递归尝试
    public int longestPalindromeSubseq1(String s) {
        char[] array = s.toCharArray();
        return f1(array,0,array.length-1);
    }
    //array[left,right]中的最长回文子序列,前提：传入的left<=right
    public static int f1(char[] array,int left,int right){
        if(left == right){
            return 1;
        }
        if(left + 1 == right){
            return array[left] == array[right] ? 2 : 1;
        }
        if(array[left] == array[right]){
            return 2 + f1(array,left+1,right-1);
        }else{
            return Math.max(f1(array,left+1,right),f1(array,left,right-1));
        }
    }

    //2.从暴力递归改为记忆化搜索
    public int longestPalindromeSubseq2(String s) {
        char[] array = s.toCharArray();
        int len = array.length;
        int[][] dp = new int[len][len];
        for(int[] d:dp){
            Arrays.fill(d,-1);
        }
        return f2(array,0,array.length-1,dp);
    }
    //array[left,right]中的最长回文子序列,前提：传入的left<=right
    public static int f2(char[] array,int left,int right,int[][] dp){
        if(left == right){
            return 1;
        }
        if(left + 1 == right){
            return array[left] == array[right] ? 2 : 1;
        }
        if(dp[left][right] != -1){
            return dp[left][right];
        }
        int ans = 0;
        if(array[left] == array[right]){
            ans = 2 + f2(array,left+1,right-1,dp);
        }else{
            ans = Math.max(f2(array,left+1,right,dp),f2(array,left,right-1,dp));
        }
        dp[left][right] = ans;
        return ans;
    }

    //3.从底到顶的动态规划
    //递归怎么调 -> 动态规划就怎么写
    public int longestPalindromeSubseq3(String s) {
        char[] array = s.toCharArray();
        int len = array.length;
        int[][] dp = new int[len][len];
        for (int i = len-1; i >= 0; i--) {
            dp[i][i] = 1;
            if(i+1 < len){
                dp[i][i+1] = array[i] == array[i+1] ? 2 : 1;
            }
            for (int j = i+2; j < len; j++) {
                if(array[i] == array[j]){
                    dp[i][j] = dp[i+1][j-1] + 2;
                }else{
                    dp[i][j] = Math.max(dp[i+1][j],dp[i][j-1]);
                }
            }
        }
        return dp[0][len-1];
    }

    //4.从底到顶的动态规划，空间压缩版
    public int longestPalindromeSubseq4(String s) {
        char[] array = s.toCharArray();
        int len = array.length;
        int[] dp = new int[len];
        for (int i = len-1; i >= 0; i--) {
            dp[i] = 1;
            if(i+1 < len){
                dp[i+1] = array[i] == array[i+1] ? 2 : 1;
            }
            //用一个变量记住左下角
            int leftDown = 1,backUp;
            for (int j = i+2; j < len; j++) {
                backUp = dp[j];
                if(array[i] == array[j]){
                    dp[j] = leftDown + 2;
                }else{
                    //dp[j-1]就是左边的值,dp[j]没有更新就是下边的值
                    dp[j] = Math.max(dp[j-1],dp[j]);
                }
                leftDown = backUp;
            }
        }
        return dp[len-1];
    }

}
