// Leetcode : 268. Missing Number

package Sorting.CyclicSort;

public class three {
    public static void main(String[] args) {

        int[] arr = {3, 0, 1};
        System.out.println(missingNumber(arr));
    }

    static int missingNumber(int[] nums){

        int i = 0;

        while(i < nums.length){

            int val = nums[i];

            if(nums[i] < nums.length && nums[i] != i){
                int temp = nums[i];
                nums[i] = nums[val];
                nums[val] = temp;
            }
            else{
                i++;
            }
        }

        for(int j=0; j<nums.length; j++){
            if(nums[j] != j){
                return j;
            }
        }

        return nums.length;
    }
}

// Time complexity is : O(N)

// The cyclic sort places each number at its correct index. Each element is swapped at most once, 
// so the total swaps are proportional to N, giving O(N) time. After that we run another loop to 
// find the missing index which is O(N). Therefore the total complexity is O(N) + O(N) = O(N) since constants 
// are ignored in Big-O notation.