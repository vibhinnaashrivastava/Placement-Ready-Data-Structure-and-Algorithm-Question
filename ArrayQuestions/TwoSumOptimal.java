package ArrayQuestions;
public class TwoSumOptimal {
    //Problem Description :- Two Sum Optimal Solution Approach.
    public static Boolean twoSumOptimal(int[] newArr, int target){
        int leftPointer = 0;
        int rightPointer = newArr.length-1;
        while(leftPointer < rightPointer){

            if(newArr[leftPointer] + newArr[rightPointer] == target){
                return true;
            }

            else if(newArr[leftPointer] + newArr[rightPointer] > target){
                rightPointer--;
            }

            else{
                leftPointer++;
            }
        }
        return false;
    }
    public static void main(String[] args){
        System.out.println("Two Sum Optimal Approach !!");
        int[] newArr = {2,5,6,8,11};
        int target = 19;
        Boolean finalOutput = twoSumOptimal(newArr, target);
        System.out.println("Two Sum Exists or not :- " + finalOutput);
    }
}
