package ZuoVideo67;

import java.io.*;
import java.util.Arrays;

/**
 * 测试链接: https://www.nowcoder.com/practice/aaefe5896cce4204b276e213e725f3ea
 */
public class Code05_BinaryTree {
    public static long mod = (long)1e9+7;
    public static int n,m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while(in.nextToken() != StreamTokenizer.TT_EOF){
            n = (int)in.nval;
            in.nextToken();
            m = (int)in.nval;

            out.println(f4(n,m));
        }
        out.flush();
        out.close();
        br.close();
    }

    /**
     * 暴力递归尝试
     * @param n: n个节点的二叉树
     * @param m: 树的高度不超过m
     * @return 有多少种结构
     */
    public static long f1(int n,int m){
        if(n == 0){
            return 1;
        }
        if(m == 0){
            return 0;
        }
        long ans = 0;
        //根节点占一个，枚举左树可能存在的节点树
        for(int left = 0;left < n;left++){
            ans = (ans % mod  + (f1(left,m-1) * f1(n-1-left,m-1))%mod)%mod;
        }
        return ans;
    }

    /**
     * 记忆化搜索
     * @param n: n个节点的二叉树
     * @param m: 树的高度不超过m
     * @param dp: 需要提取准备的缓存表,dp[n+1][m+1]并且，需要豆初始化为-1
     * @return 有多少种结构
     */
    public static long f2(int n,int m,long[][] dp){
        if(n == 0){
            return 1;
        }
        if(m == 0){
            return 0;
        }
        if(dp[n][m] != -1){
            return dp[n][m];
        }
        long ans = 0;
        //根节点占一个，枚举左树可能存在的节点树
        for(int left = 0;left < n;left++){
            ans = (ans % mod  + (f2(left,m-1,dp) * f2(n-1-left,m-1,dp))%mod)%mod;
        }
        dp[n][m] = ans;
        return ans;
    }

    /**
     * 严格位置依赖的版本
     * @param n: n个节点的二叉树
     * @param m: 树的高度不超过m
     * @return 有多少种结构
     */
    public static long f3(int n,int m){
        long[][] dp = new long[n+1][m+1];
        Arrays.fill(dp[0],1);
        for(int r = 1;r <= n;r++){
            for(int c = 1;c<=m;c++){
                for(int i = r-1;i>=0;i--){
                    dp[r][c] = (dp[r][c]%mod + (dp[i][c-1] * dp[r-1-i][c-1])%mod) % mod;
                }
            }
        }
        return dp[n][m];
    }

    /**
     * 严格位置依赖版本 + 空间压缩版
     * @param n: n个节点的二叉树
     * @param m: 树的高度不超过m
     * @return 有多少种结构
     */
    public static long f4(int n,int m){
        long[] col = new long[n+1];
        col[0] = 1;
        for(int c = 1;c <= m;c++){
            for(int r = n;r >= 1;r--){
                col[r] = 0L;
                for(int i= r-1;i >=0 ;i--){
                    col[r] = (col[r] % mod + (col[i] * col[r-1-i])%mod)%mod;
                }
            }
        }
        return col[n];
    }
}

