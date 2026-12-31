package BinarySearchQuestions;

public class MinimumElementInRotatedSorted {
    // Problem Description :- Finding the Minimum Element in the Rotated or Sorted Array.
    public static int minimumElement(int[] newArr){
        int low = 0;
        int high = newArr.length-1;
        int answer = Integer.MAX_VALUE;
        while(low <= high){
            int mid = low + (high-low)/2;;
            if(newArr[low] <= newArr[mid]){
                answer = Math.min(newArr[low], answer);
                low = mid+1;
            }
            else{
                high = mid-1;
                answer = Math.min(newArr[mid], answer);
            }
        }
        return answer;
    }
    public static void main(String[] args){
        System.out.println("Minimum Element in Rotated or Sorted Array");
        int newArr[] = {4,5,6,7,0,1,2};
        int minimumElement = minimumElement(newArr);
        System.out.println("Required minimum element is :- " + minimumElement);
    }
}
