package ArrayQuestions;
import java.util.*;

/**
 * Most-asked Java logical programs for SDE interviews.
 * Compile: javac InterviewPrograms.java
 * Run:     java InterviewPrograms
 */
public class InterviewPrograms {

    // ===================== 1. NUMBERS =====================

    // Palindrome number
    static boolean isPalindromeNumber(int n) {
        int original = n, rev = 0;
        while (n > 0) { rev = rev * 10 + n % 10; n /= 10; }
        return original == rev;
    }

    // Reverse a number
    static int reverseNumber(int n) {
        int rev = 0;
        while (n != 0) { rev = rev * 10 + n % 10; n /= 10; }
        return rev;
    }

    // Armstrong number (153 = 1^3 + 5^3 + 3^3)
    static boolean isArmstrong(int n) {
        int digits = String.valueOf(n).length(), sum = 0, temp = n;
        while (temp > 0) { sum += Math.pow(temp % 10, digits); temp /= 10; }
        return sum == n;
    }

    // Prime check - O(sqrt n)
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; (long) i * i <= n; i++) if (n % i == 0) return false;
        return true;
    }

    // Sieve of Eratosthenes - all primes up to n, O(n log log n)
    static List<Integer> sieve(int n) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= n; j += i) composite[(int) j] = true;
            }
        }
        return primes;
    }

    // Factorial (iterative and recursive)
    static long factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }

    // Fibonacci: iterative O(n), O(1) space
    static long fibonacci(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) { long c = a + b; a = b; b = c; }
        return b;
    }

    // Fibonacci with memoization
    static long fibMemo(int n, Map<Integer, Long> memo) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        long v = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        memo.put(n, v);
        return v;
    }

    // GCD (Euclid) and LCM
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
    static int lcm(int a, int b) { return a / gcd(a, b) * b; }

    // Sum of digits
    static int sumOfDigits(int n) {
        int s = 0;
        while (n > 0) { s += n % 10; n /= 10; }
        return s;
    }

    // Power of two check using bit manipulation
    static boolean isPowerOfTwo(int n) { return n > 0 && (n & (n - 1)) == 0; }

    // Swap two numbers without a third variable
    static int[] swap(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        return new int[]{a, b};
    }

    // FizzBuzz
    static void fizzBuzz(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) System.out.print("FizzBuzz ");
            else if (i % 3 == 0) System.out.print("Fizz ");
            else if (i % 5 == 0) System.out.print("Buzz ");
            else System.out.print(i + " ");
        }
        System.out.println();
    }

    // ===================== 2. STRINGS =====================

    // Reverse a string (manual, without StringBuilder.reverse)
    static String reverseString(String s) {
        char[] c = s.toCharArray();
        for (int i = 0, j = c.length - 1; i < j; i++, j--) {
            char t = c[i]; c[i] = c[j]; c[j] = t;
        }
        return new String(c);
    }

    // Palindrome string (ignores case and non-alphanumerics)
    static boolean isPalindromeString(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) return false;
            i++; j--;
        }
        return true;
    }

    // Anagram check
    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] count = new int[26];
        for (char c : a.toLowerCase().toCharArray()) count[c - 'a']++;
        for (char c : b.toLowerCase().toCharArray()) count[c - 'a']--;
        for (int x : count) if (x != 0) return false;
        return true;
    }

    // Character frequency using HashMap (LinkedHashMap keeps order)
    static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : s.toCharArray()) map.merge(c, 1, Integer::sum);
        return map;
    }

    // First non-repeating character
    static char firstNonRepeating(String s) {
        Map<Character, Integer> map = charFrequency(s);
        for (char c : s.toCharArray()) if (map.get(c) == 1) return c;
        return '\0';
    }

    // Count vowels and consonants
    static int[] vowelsAndConsonants(String s) {
        int v = 0, c = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if (!Character.isLetter(ch)) continue;
            if ("aeiou".indexOf(ch) >= 0) v++; else c++;
        }
        return new int[]{v, c};
    }

    // Remove duplicate characters, keep order
    static String removeDuplicateChars(String s) {
        Set<Character> seen = new LinkedHashSet<>();
        for (char c : s.toCharArray()) seen.add(c);
        StringBuilder sb = new StringBuilder();
        for (char c : seen) sb.append(c);
        return sb.toString();
    }

    // Reverse words in a sentence
    static String reverseWords(String s) {
        String[] w = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = w.length - 1; i >= 0; i--) {
            sb.append(w[i]);
            if (i > 0) sb.append(' ');
        }
        return sb.toString();
    }

    // Balanced parentheses using Stack
    static boolean isBalanced(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if ("({[".indexOf(c) >= 0) st.push(c);
            else if (")}]".indexOf(c) >= 0) {
                if (st.isEmpty()) return false;
                char o = st.pop();
                if ((c == ')' && o != '(') || (c == '}' && o != '{') || (c == ']' && o != '[')) return false;
            }
        }
        return st.isEmpty();
    }

    // String compression: aaabbc -> a3b2c1
    static String compress(String s) {
        if (s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) count++;
            else { sb.append(s.charAt(i - 1)).append(count); count = 1; }
        }
        return sb.toString();
    }

    // Longest substring without repeating characters (sliding window)
    static int longestUniqueSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int best = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last.containsKey(c) && last.get(c) >= start) start = last.get(c) + 1;
            last.put(c, i);
            best = Math.max(best, i - start + 1);
        }
        return best;
    }

    // ===================== 3. ARRAYS =====================

    // Largest and second largest in one pass
    static int[] largestTwo(int[] a) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) { second = first; first = x; }
            else if (x > second && x != first) second = x;
        }
        return new int[]{first, second};
    }

    // Reverse array in place
    static void reverseArray(int[] a) {
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            int t = a[i]; a[i] = a[j]; a[j] = t;
        }
    }

    // Rotate array right by k (reversal algorithm, O(n), O(1) space)
    static void rotateRight(int[] a, int k) {
        int n = a.length;
        k %= n;
        reverse(a, 0, n - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
    }
    private static void reverse(int[] a, int i, int j) {
        while (i < j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; }
    }

    // Remove duplicates from a SORTED array in place; returns new length
    static int removeDuplicatesSorted(int[] a) {
        if (a.length == 0) return 0;
        int k = 1;
        for (int i = 1; i < a.length; i++) if (a[i] != a[i - 1]) a[k++] = a[i];
        return k;
    }

    // Find duplicates using HashSet
    static Set<Integer> findDuplicates(int[] a) {
        Set<Integer> seen = new HashSet<>(), dup = new LinkedHashSet<>();
        for (int x : a) if (!seen.add(x)) dup.add(x);
        return dup;
    }

    // Missing number from 1..n using sum formula
    static int missingNumber(int[] a, int n) {
        int expected = n * (n + 1) / 2, actual = 0;
        for (int x : a) actual += x;
        return expected - actual;
    }

    // Two Sum using HashMap, O(n)
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = idx.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            idx.put(a[i], i);
        }
        return new int[]{-1, -1};
    }

    // Kadane's: maximum subarray sum
    static int maxSubarraySum(int[] a) {
        int best = a[0], cur = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    // Move all zeros to the end, keep order
    static void moveZeros(int[] a) {
        int k = 0;
        for (int x : a) if (x != 0) a[k++] = x;
        while (k < a.length) a[k++] = 0;
    }

    // Binary search (sorted array), O(log n)
    static int binarySearch(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    // Bubble sort with early exit
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Merge sort, O(n log n)
    static void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;
        int m = l + (r - l) / 2;
        mergeSort(a, l, m);
        mergeSort(a, m + 1, r);
        int[] tmp = new int[r - l + 1];
        int i = l, j = m + 1, k = 0;
        while (i <= m && j <= r) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= m) tmp[k++] = a[i++];
        while (j <= r) tmp[k++] = a[j++];
        System.arraycopy(tmp, 0, a, l, tmp.length);
    }

    // Transpose of a square matrix
    static int[][] transpose(int[][] m) {
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[0].length; j++) t[j][i] = m[i][j];
        return t;
    }

    // ===================== 4. LINKED LIST =====================

    static class Node {
        int data; Node next;
        Node(int d) { data = d; }
    }

    // Reverse a singly linked list
    static Node reverseList(Node head) {
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    // Detect cycle (Floyd's tortoise and hare)
    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // Middle of linked list
    static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }

    static Node build(int... vals) {
        Node dummy = new Node(0), t = dummy;
        for (int v : vals) { t.next = new Node(v); t = t.next; }
        return dummy.next;
    }

    static String listToString(Node h) {
        StringBuilder sb = new StringBuilder();
        for (; h != null; h = h.next) sb.append(h.data).append(h.next != null ? " -> " : "");
        return sb.toString();
    }

    // ===================== 5. PATTERNS =====================

    static void pyramid(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(" ".repeat(n - i) + "* ".repeat(i));
        }
    }

    // ===================== MAIN =====================

    public static void main(String[] args) {
        System.out.println("--- Numbers ---");
        System.out.println("Palindrome 121: " + isPalindromeNumber(121));
        System.out.println("Reverse 12345: " + reverseNumber(12345));
        System.out.println("Armstrong 153: " + isArmstrong(153));
        System.out.println("Prime 97: " + isPrime(97));
        System.out.println("Primes <= 30: " + sieve(30));
        System.out.println("Factorial 10: " + factorial(10));
        System.out.println("Fibonacci 10: " + fibonacci(10) + ", memo 50: " + fibMemo(50, new HashMap<>()));
        System.out.println("GCD(48,18): " + gcd(48, 18) + ", LCM: " + lcm(48, 18));
        System.out.println("Sum of digits 9875: " + sumOfDigits(9875));
        System.out.println("Power of two 64: " + isPowerOfTwo(64));
        System.out.println("Swap 5,10: " + Arrays.toString(swap(5, 10)));
        System.out.print("FizzBuzz 15: "); fizzBuzz(15);

        System.out.println("\n--- Strings ---");
        System.out.println("Reverse 'interview': " + reverseString("interview"));
        System.out.println("Palindrome 'A man, a plan, a canal: Panama': " + isPalindromeString("A man, a plan, a canal: Panama"));
        System.out.println("Anagram listen/silent: " + isAnagram("listen", "silent"));
        System.out.println("Char frequency 'hello': " + charFrequency("hello"));
        System.out.println("First non-repeating in 'swiss': " + firstNonRepeating("swiss"));
        System.out.println("Vowels/consonants 'Programming': " + Arrays.toString(vowelsAndConsonants("Programming")));
        System.out.println("Remove duplicate chars 'programming': " + removeDuplicateChars("programming"));
        System.out.println("Reverse words: " + reverseWords("I love Java"));
        System.out.println("Balanced '{[()]}': " + isBalanced("{[()]}") + ", '{[(])}': " + isBalanced("{[(])}"));
        System.out.println("Compress 'aaabbc': " + compress("aaabbc"));
        System.out.println("Longest unique substring 'abcabcbb': " + longestUniqueSubstring("abcabcbb"));

        System.out.println("\n--- Arrays ---");
        int[] a = {5, 3, 9, 1, 7, 9};
        System.out.println("Largest two: " + Arrays.toString(largestTwo(a)));
        int[] r = {1, 2, 3, 4, 5, 6, 7};
        rotateRight(r, 3);
        System.out.println("Rotate right by 3: " + Arrays.toString(r));
        int[] s = {1, 1, 2, 2, 3, 4, 4};
        int len = removeDuplicatesSorted(s);
        System.out.println("Remove dups sorted: " + Arrays.toString(Arrays.copyOf(s, len)));
        System.out.println("Duplicates in {1,2,3,2,4,1}: " + findDuplicates(new int[]{1, 2, 3, 2, 4, 1}));
        System.out.println("Missing number: " + missingNumber(new int[]{1, 2, 4, 5, 6}, 6));
        System.out.println("Two sum target 9: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println("Kadane: " + maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        int[] z = {0, 1, 0, 3, 12};
        moveZeros(z);
        System.out.println("Move zeros: " + Arrays.toString(z));
        System.out.println("Binary search 7: index " + binarySearch(new int[]{1, 3, 5, 7, 9}, 7));
        int[] b = {64, 34, 25, 12, 22, 11, 90};
        bubbleSort(b);
        System.out.println("Bubble sort: " + Arrays.toString(b));
        int[] m = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(m, 0, m.length - 1);
        System.out.println("Merge sort: " + Arrays.toString(m));
        System.out.println("Transpose: " + Arrays.deepToString(transpose(new int[][]{{1, 2, 3}, {4, 5, 6}})));

        System.out.println("\n--- Linked List ---");
        Node head = build(1, 2, 3, 4, 5);
        System.out.println("Original: " + listToString(head));
        System.out.println("Middle: " + middle(head).data);
        head = reverseList(head);
        System.out.println("Reversed: " + listToString(head));
        System.out.println("Has cycle: " + hasCycle(head));

        System.out.println("\n--- Pattern ---");
        pyramid(4);
    }
}
