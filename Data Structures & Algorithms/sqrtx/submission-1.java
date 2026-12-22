// - Pick the middle.
// - Square it.
// - If its square is too large, search left.
// - If its square is small enough, search right to find a potentially larger answer.

class Solution {
    public int mySqrt(int x) {
        int left = 0;
        int right = x;
        int ans = 1;
        while (left <= right)
        {
        int mid = left + (right - left) / 2;
            if ((long)mid*mid == x) 
            {
                return mid;
            }
            else if ((long)mid*mid < x) 
            {
                ans = mid;
                left = mid + 1;
            }
            else 
            {
                right = mid - 1;
            }
        }
        return ans;
        }
}
