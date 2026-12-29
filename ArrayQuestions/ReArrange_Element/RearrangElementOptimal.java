package ArrayQuestions.ReArrange_Element;
public class RearrangElementOptimal {
    //Problem Description :- Rearrange the Array Element (Optimal Solution Approach).
    public static void rearrange(int[] newArr){
        int size = newArr.length;
        int positiveIndex = 0;
        int negativeIndex = 1; 
        int[] finalArr = new int[size];
        for(int i=0; i<size; i++){
            if(newArr[i] < 0){
                finalArr[negativeIndex] = newArr[i];
                negativeIndex += 2;
            }
            else{
                finalArr[positiveIndex] = newArr[i];
                positiveIndex += 2;
            }
        }
        for(int i=0; i<size; i++){
            newArr[i] = finalArr[i];
        }
    }
    public static void main(String[] args){
        System.out.println("Rearrange Array Elements");
        int[] newArr = {3,1,-5,-2,2,-4};
        rearrange(newArr);
        int size = newArr.length;
        for(int j=0; j<size; j++){
            System.out.print(newArr[j] + " ");
        }
    }
}
