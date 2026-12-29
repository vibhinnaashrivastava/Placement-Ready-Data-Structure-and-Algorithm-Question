package ArrayQuestions.Maximum_SubArray_Sum;
public class MaximumSubArraySumBetter {
    //Problem Description :- Maximum SubArray Sum (Better Solution Approach).
    public static int subarraySum(int[] newArr){
        int size = newArr.length;
        int maxSum = 0;
        for(int i=0; i<size; i++){
            int sum = 0;
            for(int j=i; j<size; j++){
                sum += newArr[j]; 
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
    public static void main(String[] args){
        System.out.println("Maximum SubArray Sum");
        int[] newArr = {1,2,3,4,5};
        int finalMaxSum = subarraySum(newArr);
        System.out.println("Final Maxisum SubArray Sum is as follow :- " + finalMaxSum);
    }
}
