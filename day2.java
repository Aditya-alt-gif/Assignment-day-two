//1. Print N-bit Binary Numbers having more 1s than 0s
//Problem Link: https://www.geeksforgeeks.org/print-n-bit-binary-numbers-having-more-1s-than-0s/
//Objective: Generate all binary strings of length N such that, at any prefix, the number of 1’sis never less than the number of 0’s.

public class NBitBinaryMoreOnes {
    
    static void printRec(String number, int extraOnes, int remainingPlaces) {
        if (remainingPlaces == 0) {
          
            System.out.print(number + " ");
            return;
        }

        printRec(number + "1", extraOnes + 1, remainingPlaces - 1);

        
        if (extraOnes > 0) {
            printRec(number + "0", extraOnes - 1, remainingPlaces - 1);
        }
    }

    
    static void printNums(int n) {
        printRec("", 0, n);
    }

    public static void main(String[] args) {
        int n = 4;  
        printNums(n);
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//2. Delete Middle Element of a Stack using Recursion
//Problem Link: https://www.geeksforgeeks.org/delete-middle-element-of-a-stack/
//Objective: Remove the middle element from a stack without using loops or extra datastructures.

import java.util.Stack;

public class DeleteMiddleElement {
    // Recursive function to delete middle element
    static void deleteMiddle(Stack<Integer> stack, int current, int size) {
        // Base case: when current is the middle index
        if (current == size / 2) {
            stack.pop(); // Remove the middle element
            return;
        }

        // Remove the top element and recurse
        int top = stack.pop();
        deleteMiddle(stack, current + 1, size);

        // Push the element back after recursion
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        // Example stack elements
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        int size = stack.size();
        deleteMiddle(stack, 0, size);

        // Print the updated stack
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//3. Letter Combinations of a Phone Number (LeetCode – 17)
//Problem Link: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
//Objective: Given a string containing digits from 2–9, return all possible letter combinations that the number could represent.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    // Map digits to corresponding letters
    private static final Map<Character, String> digitToLetters = new HashMap<>();
    static {
        digitToLetters.put('2', "abc");
        digitToLetters.put('3', "def");
        digitToLetters.put('4', "ghi");
        digitToLetters.put('5', "jkl");
        digitToLetters.put('6', "mno");
        digitToLetters.put('7', "pqrs");
        digitToLetters.put('8', "tuv");
        digitToLetters.put('9', "wxyz");
    }

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result; // Empty input returns empty list
        }
        backtrack(result, digits, new StringBuilder(), 0);
        return result;
    }

    private void backtrack(List<String> result, String digits, StringBuilder current, int index) {
        if (index == digits.length()) {
            // If current combination length equals digits length, add to results
            result.add(current.toString());
            return;
        }

        // Get letters corresponding to current digit
        String letters = digitToLetters.get(digits.charAt(index));
        for (char letter : letters.toCharArray()) {
            current.append(letter); // Choose a letter
            backtrack(result, digits, current, index + 1); // Explore
            current.deleteCharAt(current.length() - 1); // Backtrack
        }
    }

    // Example usage
    public static void main(String[] args) {
        Solution sol = new Solution();
        String digits = "23";
        List<String> combinations = sol.letterCombinations(digits);
        System.out.println(combinations);
        // Output: [ad, ae, af, bd, be, bf, cd, ce, cf]
    }
}


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//4. 4. Combinations (LeetCode – 77)
//Problem Link: https://leetcode.com/problems/combinations/
//Objective: Given two integers n and k, return all possible combinations of k numbers out of the range 1...n.

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(n, k, 1, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int n, int k, int start, List<Integer> combination, List<List<Integer>> result) {
        // If the combination is of size k, add it to results
        if (combination.size() == k) {
            result.add(new ArrayList<>(combination));
            return;
        }

        // Iterate from start to n to generate combinations
        for (int i = start; i <= n; i++) {
            combination.add(i);                // Choose i
            backtrack(n, k, i + 1, combination, result); // Explore further
            combination.remove(combination.size() - 1); // Undo choice (backtrack)
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int n = 4;
        int k = 2;
        List<List<Integer>> combinations = sol.combine(n, k);
        System.out.println(combinations);
        // Output: [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//5. 5. Letter Tile Possibilities (LeetCode – 1079)
//Problem Link: https://leetcode.com/problems/letter-tile-possibilities/
//Objective: Given a string of tiles with possible duplicate letters, return the number ofpossible non-empty sequences you can make.

import java.util.HashMap;
import java.util.Map;

public class Solution {
    private int count = 0;

    public int numTilePossibilities(String tiles) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : tiles.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        backtrack(freq);
        return count;
    }

    private void backtrack(Map<Character, Integer> freq) {
        for (char c : freq.keySet()) {
            int currentCount = freq.get(c);
            if (currentCount == 0) {
                continue;
            }
            count++; // Count this sequence
            freq.put(c, currentCount - 1);
            backtrack(freq);
            freq.put(c, currentCount); // Backtrack
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String tiles = "AAB";
        System.out.println(sol.numTilePossibilities(tiles)); // Output: 8
    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////