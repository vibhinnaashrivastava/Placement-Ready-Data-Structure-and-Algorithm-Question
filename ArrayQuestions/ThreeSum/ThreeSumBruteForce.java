package ArrayQuestions.ThreeSum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSumBruteForce {
    // Problem Description :- Three Sum Brute Force Solution Approach.
    // Time Complexity :- O(N)*O(N)*O(N)
    // Space Complexity :- O(N)*O(N)
    public static List<List> threesum(int newArr[], int num){
        Set<List<Integer>> newSet = new HashSet<>();
        for(int i=0; i<num; i++){
            for(int j=i+1; j<num; j++){
                for(int k=j+1; k<num; k++){
                    if(newArr[i] + newArr[j] + newArr[k] == 0){
                        List<Integer> tempList = Arrays.asList(newArr[i], newArr[j], newArr[k]);
                        Collections.sort(tempList);
                        newSet.add(tempList);
                    }
                }
            }
        }
        return new ArrayList<>(newSet);
    }
    public static void main(String[] args){
        List<List> finalList = new ArrayList<>();
        System.out.println("ThreeSum in Array");
        int arr[] = {-1, 0, 1, 2, -1, -4};
        finalList = threesum(arr, arr.length);
        System.out.println(finalList);
    }
}
