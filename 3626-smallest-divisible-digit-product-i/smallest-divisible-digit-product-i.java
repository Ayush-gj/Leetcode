class Solution {

    public static int check(int n , int t){
        int prod = 1;
        int m = n;
        while(m != 0){
            int digit = m % 10;
            prod = prod * digit;
            m /= 10;
        }
        if(prod % t == 0) return n;
        return check(n + 1 , t);
    }

    public int smallestNumber(int n, int t) {
        int ans = check(n , t);
        return ans;
    }
}