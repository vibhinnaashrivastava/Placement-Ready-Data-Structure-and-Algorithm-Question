package BinarySearchQuestions;

public class SearchElementRotatedArrayDuplicate{
    public static boolean searchElementDuplicate(int[] newArr, int target){
        int low = 0;
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(newArr[mid] == target){
                return true;
            }
            // Case No. 01 :- Checking and eliminating the duplicates in the Array
            if(newArr[low] == newArr[mid] && newArr[high] == newArr[mid]){
                low++;
                high--;
            }
            // Case No. 02 :- Checking the left half is sorted or not
            else if(newArr[low] <= newArr[mid]){
                if(target <= newArr[low] && target >= newArr[high]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            // Case No. 03 :- Checking the right half is sorted or not
            else{
                if(target >= newArr[mid] && target <= newArr[high]){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        System.out.println("Search in sorted and rotated array with duplicate");
        int newArr[] = {3,1,2,3,3,3,3};
        int target = 1;
        boolean finalAnswer = searchElementDuplicate(newArr, target);
        System.out.println("Is the target is present or not :- " + finalAnswer);
    }
}
