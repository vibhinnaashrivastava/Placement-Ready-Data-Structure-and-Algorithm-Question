package BinarySearchQuestions;

public class SingleElement {
    // Problem Description :- Finding the single element in the Sorted Array.
    // Time Complexity is :- O(log(n))
    // Space Complexity is :- O(1)
    public static int singleElement(int[] newArr){
        int n = newArr.length;
        // Condition :- If we have single element in the Array.
        if(n == 1){
            return newArr[0];
        }
        // Search Space start from Index 1 to Index (n-2)
        // Edge Case No. 01 :- For Index 0
        if(newArr[0] != newArr[1]){
            return newArr[0];
        }
        // Edge Case No. 02 :- For Index (n-2)
        if(newArr[n-1] != newArr[n-2]){
            return newArr[n-1];
        }
        int low = 1;
        int high = n-2;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(newArr[mid] != newArr[mid-1] && newArr[mid] != newArr[mid+1]){
                return newArr[mid];
            }
            if(newArr[mid] % 2 == 1 && newArr[mid] == newArr[mid-1] || newArr[mid] % 2 == 0 && newArr[mid+1] == newArr[mid]){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        System.out.println("Finding the Single Element in the Sorted Array");
        int newArr[] = {1,1,2,2,3,3,4,5,5,6,6};
        int finalValue = singleElement(newArr);
        if(finalValue == -1){
            System.out.println("There is no single element in the Array");
        }
        else{
            System.out.println("Required single element in the Array is :- " + finalValue);
        }
    }
}
