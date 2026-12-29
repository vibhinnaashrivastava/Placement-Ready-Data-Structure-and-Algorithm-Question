package ArrayQuestions.Maximum_SubArray_Sum;

public class MaximumSubArraySumOptimal {
    //Problem Description :- Maximum SubArray Sum (Optimal Solution Approach).
    //Important Note :- Algorithm we used here is "KADANNE'S ALGORITHM".
    public static int subarraySum(int[] newArr){
        int size = newArr.length;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0; i<size; i++){
            sum += newArr[i];
            maxSum = Math.max(maxSum, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args){
        System.out.println("Maximum SubArray Sum (Kadannes Algorithm)");
        int[] newArr = {-1,2,-3,4, 5};
        int finalMaxSum = subarraySum(newArr);
        System.out.println("Final Maximum SubArray Sum is as follow :- " + finalMaxSum);
    }
}





