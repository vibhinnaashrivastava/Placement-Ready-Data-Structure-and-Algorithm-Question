package ArrayQuestions.Consecutive_Sequence;
public class ConsecutiveSequence {
    // Problem Description :- Longest Consecutive Sequence in Array (Brute Fore Solution Approach).
    public static boolean linearSearch(int[] newArr, int sum){
        int size = newArr.length;
        for(int j=0; j<size; j++){
            if(newArr[j] == sum){
                return true;
            }
        }
        return false;
    }
    public static int consecutive(int[] newArr, int size){
        int longest = 1;
        for(int i=0; i<size; i++){
            int newVar = newArr[i];
            int count = 1;
            while(linearSearch(newArr, newVar+1) == true){
                newVar = newVar + 1;
                count = count + 1;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }
    public static void main(String[] agrs){
        System.out.println("Longest Consecutive Sequence Brute Force Solution");
        int[] newArr = {102, 4, 100, 1, 101, 3, 2, 1, 1, 103, 104, 105};
        int size = newArr.length;
        int finalLength = consecutive(newArr, size);
        System.out.println("Length of longest consecutive sequence is as follow :- " + finalLength);
    }
}
