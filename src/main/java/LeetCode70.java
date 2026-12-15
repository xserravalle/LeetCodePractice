// LEET CODE 70 - CLIMBING STAIRS (FIBONACCI)
// YOU ARE CLIMBING A STAIRCASE. IT TAKES n STEPS TO REACH THE TOP. EACH TIME YOU CAN EITHER CLIMB
// 1 OR 2 STEPS. IN HOW MANY DISTINCT WAYS CAN YOU CLIMB TO THE TOP?

public class LeetCode70 {
    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int twoStepsBack = 1;
        int oneStepBack = 2;

        for (int i = 3; i <= n; i++) {
            int current = oneStepBack + twoStepsBack;
            twoStepsBack = oneStepBack;
            oneStepBack = current;
        }

        return oneStepBack;
    }

    public static void main(String[] args) {
        System.out.println("Ways to climb 2 stairs: " + climbStairs(2));
        System.out.println("Ways to climb 3 stairs: " + climbStairs(3));
        System.out.println("Ways to climb 4 stairs: " + climbStairs(4));
    }
}
