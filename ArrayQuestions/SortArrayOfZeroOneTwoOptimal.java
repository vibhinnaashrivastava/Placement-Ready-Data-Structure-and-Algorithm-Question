package ArrayQuestions;
public class SortArrayOfZeroOneTwoOptimal {
    //Problem Description :- Sort Array of Zero's, One's or Two's (Optimal Solution Approach).
    //Important Note :- New Algorithm Introduces "DUTCH NORMAL FLAG ALGORITHM"
    public static void swapValues(int[] newArr, int lowPointer, int midPointer){
        int temp = newArr[lowPointer];
        newArr[lowPointer] = newArr[midPointer];
        newArr[midPointer] = temp;
    }
    public static void sortArray(int[] newArr){
        int lowPointer = 0;
        int midPointer = 0;
        int highPointer = newArr.length-1;
        while(midPointer <= highPointer){
            if(newArr[midPointer] == 0){
                swapValues(newArr, lowPointer, midPointer);
                lowPointer++;
                midPointer++;
            }
            else if(newArr[midPointer] == 1){
                midPointer++;
            }
            else{
                swapValues(newArr, midPointer, highPointer);
                highPointer--;
            }
        }
    }
    public static void main(String[] args){
        System.out.println("Sort an Array of Zero's, One's and Two's");
        int[] newArr = {0,1,1,0,1,2,1,2,0,0,0};
        sortArray(newArr);
        for(int i=0; i<newArr.length; i++){
            System.out.println(newArr[i]);
        }
    }
}




