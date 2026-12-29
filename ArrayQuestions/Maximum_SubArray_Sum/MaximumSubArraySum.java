package ArrayQuestions.Maximum_SubArray_Sum;
public class MaximumSubArraySum {
    //Problem Description :- Maximum SubArray Sum (Brute Force Solution Approach).
    public static int subarraySum(int[] newArr){
        int maxSum = 0;
        for(int i=0; i<newArr.length; i++){
            for(int j=0; j<newArr.length; j++){
                int sum = 0;
                for(int k=i; k<=j; k++){
                    sum += newArr[k];
                    maxSum = Math.max(maxSum, sum);
                }
            }
        }
        return maxSum;
    }
    public static void main(String[] args){
        System.out.println("Maximum SubArray Sum");
        int[] newArr = {-1,2,3,4,6};
        int maxSum = subarraySum(newArr);
        System.out.println("Maximum SubArray Sum is as follow :- " + maxSum);
    }
}
