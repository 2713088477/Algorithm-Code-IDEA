package ZuoVideo67;

import java.util.Arrays;

//测试链接: https://leetcode.cn/problems/longest-common-subsequence/
public class Code03_LongestCommonSubsequence {
    //最原始的暴力递归
    public int longestCommonSubsequence1(String text1, String text2) {
        char[] s1 = text1.toCharArray();
        char[] s2 = text2.toCharArray();
        return f1(s1,s2,s1.length-1,s2.length-1);
    }
    public int f1(char[] s1,char[] s2,int index1,int index2){
        if(index1 <0 || index2 <0){
            return 0;
        }
        int ans1 = f1(s1,s2,index1-1,index2);
        int ans2 = f1(s1,s2,index1,index2-1);
        int ans3 = f1(s1,s2,index1-1,index2-1);
        int ans4 = s1[index1] == s2[index2] ? ans3 + 1 : 0;
        return Math.max(Math.max(ans1,ans2),Math.max(ans3,ans4));
    }

    //优化后的暴力递归
    //优化1：考虑到后面改从底到顶时候，下标的维护，用长度，而不是用下表
    //优化2：f(s1,s2,index1-1,index2-1) <= f(s1,s2,index1-1,index2)、f(s1,s2,index1-1,index2-1) <= f(s1,s2,index1,index2-1)，所以这个是个废答案
    //优化3：如果s1[index1] == s2[index2]，当前能构成+1的收益，直接构成是对答案最优的(自然智慧，长度变短，答案肯定更小)
    public int longestCommonSubsequence2(String text1, String text2) {
        char[] s1 = text1.toCharArray();
        char[] s2 = text2.toCharArray();
        return f2(s1,s2,s1.length,s2.length);
    }
    public int f2(char[] s1,char[] s2,int len1,int len2){
        if(len1==0 || len2==0){
            return 0;
        }
        //优化3让这个s1[index1-1] == s2[index2-1]变为了互斥条件
        int ans = 0;
        if(s1[len1-1] == s2[len2-1]){
            ans = f2(s1,s2,len1-1,len2-1)+1;
        }else{
            ans = Math.max(f2(s1,s2,len1-1,len2),f2(s1,s2,len1,len2-1));
        }
        return ans;
    }

    //基于优化后的暴力递归 改为 记忆化搜索
    public int longestCommonSubsequence3(String text1, String text2) {
        char[] s1 = text1.toCharArray();
        char[] s2 = text2.toCharArray();
        int n = s1.length,m = s2.length;
        int[][] dp = new int[n+1][m+1];
        for(int[] d:dp){
            Arrays.fill(d,-1);
        }
        return f3(s1,s2,s1.length,s2.length,dp);
    }
    public int f3(char[] s1,char[] s2,int len1,int len2,int[][] dp){
        if(len1==0 || len2==0){
            return 0;
        }
        if(dp[len1][len2] != -1){
            return dp[len1][len2];
        }
        int ans = 0;
        if(s1[len1-1] == s2[len2-1]){
            ans = f3(s1,s2,len1-1,len2-1,dp)+1;
        }else{
            ans = Math.max(f3(s1,s2,len1-1,len2,dp),f3(s1,s2,len1,len2-1,dp));
        }
        dp[len1][len2] = ans;
        return ans;
    }

    //记忆化搜索 改为 从底到顶的动态规划
    public int longestCommonSubsequence4(String text1, String text2) {
        char[] s1 = text1.toCharArray();
        char[] s2 = text2.toCharArray();
        int n = s1.length,m = s2.length;
        int[][] dp = new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1[i-1] == s2[j-1]){
                    dp[i][j] = dp[i-1][j-1] + 1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }

    //从底到顶的动态规划 改为 空间压缩
    public int longestCommonSubsequence5(String text1, String text2) {
        char[] s1,s2;
        if(text1.length() > text2.length()){
            s1 = text1.toCharArray();
            s2 = text2.toCharArray();
        }else{
            s1 = text2.toCharArray();
            s2 = text1.toCharArray();
        }
        int n = s1.length,m = s2.length;
        int[] dp = new int[m+1];
        for(int i=1;i<=n;i++){
            //用一个变量来记住左上角的值
            int leftUp = 0,backup;
            for(int j=1;j<=m;j++){
                backup = dp[j];
                if(s1[i-1] == s2[j-1]){
                    dp[j] = leftUp + 1;
                }else{
                    //dp[j-1]代表左边的值，dp[j]没更新之前，代表上边的值
                    dp[j] = Math.max(dp[j-1],dp[j]);
                }
                leftUp = backup;
            }
        }
        return dp[m];
    }

}
