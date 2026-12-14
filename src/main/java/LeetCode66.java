// LEET CODE 66 - PLUS ONE
// YOU ARE GIVEN A LARGE INTEGER, REPRESENTED AS AN INTEGER ARRAY digits, WHERE digits[i] IS THE ith DIGIT OF THE
// INTEGER. THE DIGITS ORDERED FROM MOST SIGNIFICANT TO LEAST SIGNIFICANT IN LEFT-TO-RIGHT ORDER. THE LARGE
// INTEGER DOES NOT CONTAIN ANY LEADING 0'S.
// INCREMENT THE LARGE INTEGER BY ONE, AND RETURN THE RESULTING ARRAY OF DIGITS.

import java.util.Arrays;

public class LeetCode66 {
    public int[] plusOne (int[] digits) {
        for (int i = digits.length-1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
        }

        int[] digitsExpanded = new int[digits.length + 1];
        digitsExpanded[0] = 1;
        return digitsExpanded;
    }

    public void main(String[] args) {
        int[] test1 = {1, 2, 3};
        System.out.println("Test array 1: " + Arrays.toString(test1));
        System.out.println("PlusOne: " + Arrays.toString(plusOne(test1)));

        int[] test2 = {9, 9};
        System.out.println("Test array 2: " + Arrays.toString(test2));
        System.out.println("PlusOne: " + Arrays.toString(plusOne(test2)));
    }
}
