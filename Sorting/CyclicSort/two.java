package Sorting.CyclicSort;

import java.util.Arrays;

public class two {
    public static void main(String[] args) {
        
        int[] nums = {3, 0, 1};

        fun(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void fun(int[] nums){

        for(int i=0; i<nums.length; i++){

            int val = nums[i];

            if(nums[i] != i){
                int temp = nums[i];
                nums[i] = nums[val];
                nums[val] = temp;
            }
        }
    }
}
