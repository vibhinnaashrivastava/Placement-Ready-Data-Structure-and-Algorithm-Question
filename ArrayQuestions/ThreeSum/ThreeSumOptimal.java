package ArrayQuestions.ThreeSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSumOptimal {
    // Problem Description :- Three Sum Optimal Solution Approach (Using Two Pointer Approach).
    // Time Complexity :- O(N * log(N))
    // Space Complexity :- 
    public static List<List<Integer>> threeSumOptimal(int[] newArr, int num){
        List<List<Integer>> newList = new ArrayList<>();
        Arrays.sort(newArr);
        for(int i=0; i<num; i++){
            if(i>0 && newArr[i] == newArr[i-1]){
                continue;
            }
            int leftPointer = i+1;
            int rightPointer = num-1;
            while(leftPointer < rightPointer){
                int sum = newArr[i] + newArr[leftPointer] + newArr[rightPointer];
                if(sum < 0){
                    leftPointer++;
                }
                else if(sum > 0){
                    rightPointer--;
                }
                else{
                    newList.add(Arrays.asList(newArr[i], newArr[leftPointer], newArr[rightPointer]));
                    leftPointer++;
                    rightPointer--;
                    
                    while((leftPointer<rightPointer) && newArr[leftPointer] == newArr[leftPointer - 1]){
                        leftPointer++;
                    }
                    while((leftPointer<rightPointer) && newArr[rightPointer] == newArr[rightPointer + 1]){
                        rightPointer--;
                    }
                }
            }
        }
        return newList;
    }
    public static void main(String[] args){
        System.out.println("Three Sum Optimal Solution");
        int arr[] = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSumOptimal(arr, arr.length));
    }
}
