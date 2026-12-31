package BinarySearchQuestions;

public class SearchElementRotatedArray {
    public static int search(int newArr[], int target){
        int low = 0;
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(newArr[mid] == target){
                return mid;
            }
            // Case No. 01 :- Checking the left half is sorted or not
            if(newArr[low] <= newArr[mid]){
                if(target >= newArr[low] && target < newArr[mid]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            // Case No. 02 :- Checking the right half is sorted or not.
            else{
                if(target <= newArr[mid] && newArr[high] > target){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
        }
        return -1;
    }
    // Problem Description :- Search Element in the Sorted and Rotated Array.
    public static void main(String[] args){
        System.out.println("Search Element in Sorted and Rotated Array");
        int newArr[] = {4,5,6,7,0,1,2};
        int target = 0;
        int answer = search(newArr, target);
        if(answer != -1){
            System.out.println("Element fount at the index of :- " + answer);
        }
        else{
            System.err.println("Element is not in the Array");
        }
    }
}
