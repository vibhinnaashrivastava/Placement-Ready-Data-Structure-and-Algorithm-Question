package BinarySearchQuestions;
public class BinarySearchAlgoRecursive {
    public static int binarySearchRecursive(int[] newArr, int target, int low, int high){
        int mid = low + (high - low)/2;
        if(low > high){
            return -1;
        }
        if(newArr[mid] == target){
            return mid;
        }
        else if(newArr[mid] > target){
            return binarySearchRecursive(newArr, target, low, mid - 1);
        }
        else{
            return binarySearchRecursive(newArr, target, mid + 1, high);
        }
    }
    public static void main(String[] args){
        System.out.println("Binary Search Algorithm using Recursive Method");
        int newArr[] = {1,2,3,4,5,6,7,8,9,10};
        int target = 6;
        int low = 0;
        int high = newArr.length-1;
        int finalIndex = binarySearchRecursive(newArr, target, low, high);
        if(finalIndex != -1){
            System.out.println("Required index of the given " + target + " is :- " + finalIndex);
        }
        else{
            System.out.println("Given target is not present in the given Array");
        }
    }
}
