package ArrayQuestions.ThreeSum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSumBetter {
    //Problem Descriptin :- Three Sum Better Solution Approach.
    //Time Complexity :- O(N)*O(N)
    //Space Complexity :- 
    public static List<List> threeSum(int[] newArr, int num){
        Set<List<Integer>> newSet = new HashSet<>();
        for(int i=0; i<num; i++){
            Set<Integer> secSet = new HashSet<>();
            for(int j=i+1; j<num; j++){
                int thirdElement = -(newArr[i] + newArr[j]);
                if(secSet.contains(thirdElement)){
                    List<Integer> newTemp = Arrays.asList(newArr[i], newArr[j], thirdElement);
                    Collections.sort(newTemp);
                    newSet.add(newTemp);
                }
                secSet.add(newArr[j]);
            }
        }
        return new ArrayList<>(newSet);
    }
    public static void main(String[] args){
        List<List> finalList = new ArrayList<>();
        System.out.println("Three Sum Better Solution");
        int[] newArr = {-1, 0, 1, 2, -1, -4};
        finalList = threeSum(newArr, newArr.length);
        System.out.println(finalList);
    }
}
