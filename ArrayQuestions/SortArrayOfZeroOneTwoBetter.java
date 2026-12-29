package ArrayQuestions;
public class SortArrayOfZeroOneTwoBetter {
    //Problem Description :- Sort Array of Zero's, One's or Two's (Better Solution Approach).
    public static void sortArray(int[] newArr){
        int size = newArr.length;
        int countZero = 0;
        int countOne = 0;
        int countTwo = 0;
        for(int i=0; i<size; i++){
            if(newArr[i] == 0){
                countZero++;
            }
            else if(newArr[i] == 1){
                countOne++;
            }
            else{
                countTwo++;
            }
        }
        for(int j=0; j<countZero; j++){
            while(countZero > 0){
                newArr[j] = 0;
                countZero--;
                j++;
            }
            while(countOne > 0){
                newArr[j] = 1;
                countOne--;
                j++;
            }
            while(countTwo > 0){
                newArr[j] = 2;
                countTwo--;
                j++;
            }
        }
    }
    public static void main(String[] args){
        System.out.println("Sorted an Array of Zero's, One's, and Two's");
        int[] newArr = {0,1,1,0,1,2,1,2,0,0,0};
        sortArray(newArr);
        for(int i=0; i<newArr.length; i++){
            System.out.println(newArr[i]);
        }
    }
}
