package ArrayQuestions.ReArrange_Element;
public class RearrangeElement{
    //Problem Description :- Rearranging Array Element (Brute Force Solution Approach).
    public static void rearrange(int[] newArr){
        int size = newArr.length;
        int[] positiveArray = new int[size/2];
        int[] negativeArray = new int[size/2];
        int positiveIndex = 0;
        int negativeIndex = 0;
        for(int i=0; i<size; i++){
            if(newArr[i] > 0){
                positiveArray[positiveIndex] = newArr[i];
                positiveIndex++;
            }
            else{
                negativeArray[negativeIndex] = newArr[i];
                negativeIndex++;
            }
        }
        for(int i=0; i<size/2; i++){
            newArr[2*i] = positiveArray[i];
            newArr[2*i+1] = negativeArray[i];
        }
    }
    public static void main(String[] args){
        System.out.println("Rearrange Element");
        int[] newArr = {3,1,-2,-5,2,-4};
        rearrange(newArr);
        int size = newArr.length;
        for(int i=0; i<size; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}