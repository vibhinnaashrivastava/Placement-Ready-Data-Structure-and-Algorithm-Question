package ArrayQuestions.TwoSum;

import java.util.HashMap;
import java.util.Map;

public class TwoSumBetter {

    // Two Sum - Better Approach
    public static boolean twoSumBetter(int[] newArr, int target) {

        Map<Integer, Integer> mpp = new HashMap<>();

        for (int i = 0; i < newArr.length; i++) {

            int valueOne = newArr[i];
            int valueTwo = target - valueOne;

            // Check whether the complement exists
            if (mpp.containsKey(valueTwo)) {
                return true;
            }

            // Store the current element and its index
            mpp.put(valueOne, i);
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println("Two Sum Better Approach !!");

        int[] newArr = {2, 6, 5, 8, 11};
        int target = 16;

        boolean finalOutput = twoSumBetter(newArr, target);

        System.out.println("Two Sum is possible or not: " + finalOutput);
    }
}
