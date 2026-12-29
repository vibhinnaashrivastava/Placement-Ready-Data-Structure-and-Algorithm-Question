package ArrayQuestions.ReArrange_Element;
public class RearrangeElementSpecial {
    //Problem Description :- Rearrange Array Element when Number of Positive Element is not equals to the Number of Negative Element and Vice Versa. 
    public static void rearrangeElements(int[] newArr, int size, int negativeCount, int positiveCount){
        int positiveArray[] = new int[positiveCount];
        int negativeArray[] = new int[negativeCount];
        int positiveIndex = 0;
        int negativeIndex = 0;
        for(int i=0; i<size; i++){
            if(newArr[i] < 0){
                negativeArray[negativeIndex] = newArr[i];
                negativeIndex++;
            }
            else{
                positiveArray[positiveIndex] = newArr[i];
                positiveIndex++;
            }
        }
        //System.out.println(positiveArray.length);
        int minLength = Math.min(negativeArray.length, positiveArray.length);
        for(int i=0; i<minLength; i++){
            newArr[2*i] = positiveArray[i];
            newArr[2*i+1] = negativeArray[i];
        }
        int newIndex = negativeArray.length * 2;
        for(int i=negativeArray.length; i<positiveArray.length; i++){
            newArr[newIndex] = positiveArray[i];
            newIndex++;
        }
    }
    public static void main(String[] args){
        System.out.println("Rearrange Array Element Special Case");
        int [] newArr = {1,2,3,4,-6,-7};
        int size = newArr.length;
        int negativeCount = 0;
        int positiveCount = 0;
        for(int i=0; i<size; i++){
            if(newArr[i] < 0){
                negativeCount++;
            }
            else{
                positiveCount++;
            }
        }
        rearrangeElements(newArr, size, negativeCount, positiveCount);
        System.out.println("New Arranged Array is as follows :- ");
        for(int i=0; i<size; i++){
            System.out.println(newArr[i] + " ");
        }
    }
}