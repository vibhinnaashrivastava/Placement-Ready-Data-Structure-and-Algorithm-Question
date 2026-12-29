package BinarySearchQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FirstAndLastOccurence {
    public static int lowerBound(int newArr[], int target){
        int answer = newArr.length;
        int low = 0; 
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(newArr[mid] >= target){
                answer = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return answer;
    }
    public static int upperBound(int newArr[], int target){
        int answer = newArr.length;
        int low = 0;
        int high = newArr.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(newArr[mid] > target){
                answer = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return answer;
    }
    public static List<List<Integer>> firstLastOccurence(int newArr[], int target){
        List<List<Integer>> newList = new ArrayList<>();
        int first = lowerBound(newArr, target);
        if(first == newArr.length ||newArr[first] != target){
            System.out.println("First Occurence of " + target + " is not present in the Arrayo");
        }
        int second = upperBound(newArr, target);
        int last = second - 1;
        newList.add(Arrays.asList(first, last));
        return newList;
    }
    //Problem Description :- FIrst and Last Occurence of the Element in the Array.
    public static void main(String[] args){
        List<List<Integer>> finalList = new ArrayList<>();
        System.out.println("First and Last Occurence of Element in the Array");
        int newArr[] = {2,4,6,8,8,8,9,10,11};
        int target = 8;
        finalList = firstLastOccurence(newArr, target);
        System.out.println("First and Last Occurence of " + target + " are: " + finalList);
    }
}
