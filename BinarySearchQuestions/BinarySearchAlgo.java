package BinarySearchQuestions;
public class BinarySearchAlgo {
    // Problem Description :- Binary Search Algorithm (Iterative Approach).
    public static int binarySearch(int[] newArr, int target){
        int low = 0;
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(newArr[mid] == target){
                return mid;
            }
            else if(newArr[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        System.out.println("Binary Search Algorithm");
        int newArr[] = {1,2,3,4,5,6,7,8,9,10};
        int target = 1;
        int finalIndex = binarySearch(newArr, target);
        if(finalIndex != -1){
            System.out.println("Required value " + target + "is located at the index :- " + finalIndex);
        }
        else{
            System.out.println("Required target is not present in the given Array");
        }
    }
}
