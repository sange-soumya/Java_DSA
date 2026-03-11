// Leetcode : 448 

package Sorting.CyclicSort;
import java.util.*;
public class four {
    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println(findDisappearedNumbers(arr));
    }

    static List<Integer> findDisappearedNumbers(int[] arr){

        int i=0; 

        while(i < arr.length){

            int val = arr[i]; // val = 4

            if(arr[i] != arr[val-1]){ // 4!=7
                int temp = arr[i];    // temp = 4
                arr[i] = arr[val-1];  // arr[0] = 7
                arr[val-1] = temp;    // arr[3] = 4 
            }
            else{
                i++;
            }
        }

        ArrayList<Integer> list = new ArrayList<>();
        
        for(int j=0; j<arr.length; j++){

            int crt_val = arr[j];

            if(arr[j] != j+1){ // 
                list.add(j+1);
            }
        }

        return list;
    }
}

// Time Complexity : O(N)

// The algorithm first uses cyclic sort to place each number at its correct index. 
// Since each element can be swapped at most once, the total number of swaps is at most N, giving O(N) time. 
// After that, we perform a linear scan of the array to find indices where arr[i] ≠ i + 1, which also takes O(N). 
// Therefore the overall time complexity is O(N).

// Space Complexity : O(N)
// For space complexity, we use an ArrayList to store the missing numbers,
// which in the worst case may contain up to N elements, so the space complexity is O(N).