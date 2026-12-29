package ArrayQuestions.Longest_SubArray_With_Sum_K;
public class LongestSubArrayWithSumKOptimal{
    // Problem Description :- Longest SubArray With Sum K (Optimal Approach).
    public static int longestSubArray(int[] newArr, int valueSum){
        int rightPointer = 0;
        int leftPointer = 0;
        int sum = 0;
        int maxLength = 0;
        int size = newArr.length;
        while(rightPointer < size){

            sum += newArr[rightPointer];

            if(sum > valueSum){
                sum -= newArr[leftPointer];
                leftPointer++;
            }

            if(sum == valueSum){
                maxLength = Math.max(maxLength, rightPointer-leftPointer+1);
            }

            rightPointer++;
        }
        return maxLength;
    }
    public static void main(String[] args){
        System.out.println("Longest SubArray With Sum K Optimal Approach !!");
        //int[] newArr = {1,2,3,1,1,1,1,4,2,3};
        int[] newArr = {2,0,0,3};
        int valueSum = 3;
        int finalLength = longestSubArray(newArr, valueSum);
        System.out.println("Longest Subarray length is as follows :- " + finalLength);
    }
}