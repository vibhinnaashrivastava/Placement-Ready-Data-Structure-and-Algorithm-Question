package ArrayQuestions.Longest_SubArray_With_Sum_K;
import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayWithSumK {
    //Problem Description :- Longest Subarray with sum K (Better Approach).

    public static int longestSubArray(int[] newArr, int valueSum){
        Map<Integer, Integer> mpp = new HashMap<>();
        int sum = 0;
        int maxLength = 0; 
        for(int i=0; i<newArr.length; i++){
            sum += newArr[i];
            
            if(sum == valueSum){
                maxLength = i+1;
            }
            if(mpp.containsKey(sum-valueSum)){
                maxLength = Math.max(maxLength, i-mpp.get(sum-valueSum));
            }
            if(!mpp.containsKey(sum)){
                mpp.put(sum, i);
            }
        }
        return maxLength;
    }
    public static void main(String[] args){
        System.out.println("Longest Subarray with sum K Problem");
        int[] newArr = {1,2,3,1,1,1,1,4,2,3};
        //int[] newArr = {2,0,0,0,3};
        int valueSum = 6;
        int finalMaxLength = longestSubArray(newArr, valueSum);
        System.out.println("Longest subarray is as follows :- " + finalMaxLength);
    }
}
