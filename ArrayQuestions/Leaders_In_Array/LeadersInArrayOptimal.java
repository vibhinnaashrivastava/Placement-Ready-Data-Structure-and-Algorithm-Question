package ArrayQuestions.Leaders_In_Array;

import java.util.ArrayList;

public class LeadersInArrayOptimal {
    // Problem Description :- Leaders in Array (Optimal Solution Approach).
    public static ArrayList<Integer> leaders(int[] newArr, int size){
        ArrayList<Integer> newList = new ArrayList<>();
        int maxValue = Integer.MIN_VALUE;
        for(int i=size-1; i>=0; i--){
            if(newArr[i] > maxValue){
                newList.add(newArr[i]);
            }
            maxValue = Math.max(newArr[i], maxValue);
        }
        return newList;
    }
    public static void main(String[] args){
        System.out.println("Leaders in Array");
        int[] newArr = {10, 22, 4, 3, 0, 6};
        int size = newArr.length;
        ArrayList<Integer> finalList = leaders(newArr, size);
        System.out.println(finalList);
    }
}
