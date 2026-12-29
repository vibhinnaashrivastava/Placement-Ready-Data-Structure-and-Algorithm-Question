package BinarySearchQuestions;
public class LowerBound {
    public static int calculateLowerBound(int[] newArr, int target){
        int answer = newArr.length;
        int low = 0;
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(newArr[mid] >= target){
                answer = newArr[mid];
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return answer;
    }
    public static void main(String[] args){
        System.out.println("Lower Bound in Binary Search");
        int newArr[] = {10,20,30,40,50,60,70,70,80,90};
        int target = 40;
        int answer = calculateLowerBound(newArr, target);
        System.out.println("Required lower bound of " + target + " is :- " + answer);
    }
}
