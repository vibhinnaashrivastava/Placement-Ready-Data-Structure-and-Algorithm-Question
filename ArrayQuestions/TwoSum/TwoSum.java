package ArrayQuestions.TwoSum;
public class TwoSum {
    //Problem Description :- Two Sum Problem (Brute Force Approach).
    public static Boolean twoSumBrute(int[] newArr, int target){
        for(int i=0; i<newArr.length; i++){
            for(int j=i+1; j<newArr.length; j++){
                int newSum = newArr[i] + newArr[j];
                if(newSum == target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        System.out.println("Two SUm Problem");
        int[] newArr = {1,2,3,1,1,1,1,4,2,3};
        int target = 20;
        Boolean finalOutput = twoSumBrute(newArr, target);
        System.out.println("Two Sum is possible :- " + finalOutput);
    }
}
 