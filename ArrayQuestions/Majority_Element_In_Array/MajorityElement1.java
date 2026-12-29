package ArrayQuestions.Majority_Element_In_Array;
public class MajorityElement1 {
    //Problem Description :- Majority Element in the Array (Appear more than (size/2) times) Brute Force Solution Approach.
    public static int majorityElement(int[] newArr){
        int size = newArr.length;
        for(int i=0; i<size; i++){
            int count = 0;
            for(int j=0; j<size; j++){
                if(newArr[i] == newArr[j]){
                    count++;
                }
                if(count > size/2){
                    return newArr[i];
                }
            }
        }
        return 0;
    }
    public static void main(String[] args){
        System.out.println("Majority Element 1");
        int[] newArr = {1,1,2,3,3,3,3};
        int majorElement = majorityElement(newArr);
        System.out.println("Major Element is as follow :- " + majorElement);
    }
}
