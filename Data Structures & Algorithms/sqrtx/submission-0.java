class Solution {
    public int mySqrt(int x) {
        int ans = 0;

        for (int i = 0; i <= x / 2; i++) {
            if (x < 2) {
    return x;
}
            if ((long)i * i <= x) {
                ans = i;
            } else {
                break;
            }
        }

        return ans;
    }
}
