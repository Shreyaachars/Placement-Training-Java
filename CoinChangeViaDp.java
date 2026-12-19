import java.util.Arrays;

public class CoinChangeViaDp {
    public static int denom(int[] coins, int amt){
        int size=amt+1;
        int[]dp=new int[size];
        Arrays.fill(dp,size);
        dp[0]=0;
        for(int coin:coins)
            for(int index=coin;index<amt;index++)
        dp[index]=Math.min(dp[index],
                    dp[index-coin]+1);
            if(dp[amt]<size)
                return dp[amt];
            else
                return -1;
    }
    public static void main(String[] args) {
        int coin[]={1,2,5},req=11;

        System.out.println(denom(coin, req));
    }
}
