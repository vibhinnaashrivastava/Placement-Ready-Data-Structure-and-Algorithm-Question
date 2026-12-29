package ArrayQuestions.Leaders_In_Array;

import java.util.ArrayList;

public class LeadersInArray {
    // Problem Description :- Leaders in Array (Brute Force Solution Approach).
    public static ArrayList leaders(int[] newArr, int size){
        ArrayList<Integer> newList = new ArrayList<>();
        for(int i=0; i<size; i++){
            boolean leader = true;
            for(int j=i+1; j<size; j++){
                if(newArr[i] < newArr[j]){
                    leader = false;
                    break;
                }
            }
            if(leader == true){
                newList.add(newArr[i]);
            }
        }
        return newList;
    }
    public static void main(String[] args){
        System.out.println("Leaders in Array");
        int[] newArr = {10, 22, 12, 3, 0, 6};
        int size = newArr.length;
        ArrayList<Integer> finalList = leaders(newArr, size);
        System.out.println("Leaders Array are as follow :- ");
        System.out.println(finalList);
    }
}

