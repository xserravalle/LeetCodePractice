// LEETCODE 69 - A NICE SQRT
// GIVEN A NON-NEGATIVE INTEGER x, RETURN THE SQUARE ROOT OF x ROUNDED DOWN TO THE NEAREST INTEGER. THE RETURNED INTEGER
// SHOULD BE NON-NEGATIVE AS WELL. YOU MUST NOT USE ANY BUILT-IN EXPONENT FUNCTION OR OPERATOR.

// RAN THIS ONE OUT WITH ASSISTANCE BECAUSE MY LACK OF MATH BRAIN COULDN'T VISUALIZE IT MENTALLY. GLAD I DID, BECAUSE
// MY APPROACH WOULD HAVE BEEN WRONG ANYWAY.. AND NOW I GET TO LEARN A LITTLE BIT OF BINARY SEARCH IN THE PROCESS.

public class LeetCode69 {
    public static int mySqrt(int x) {
        if (x < 2) {
            return x;
        }

        long left = 1;
        long right = x / 2;
        int ans = 0;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long square = mid * mid;

            if (square == x) {
                return (int) mid;
            } else if (square < x) {
                ans = (int) mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println("Testing sqrt of 4: " + mySqrt(4));
        System.out.println("Testing sqrt of 9: " + mySqrt(9));
    }
}
