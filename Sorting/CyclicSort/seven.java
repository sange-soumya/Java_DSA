package Sorting.CyclicSort;

import java.util.Arrays;

public class seven {
    public static void main(String[] args) {

        int[] nums = {1, 1};
        System.out.println(Arrays.toString(findErrorNums(nums)));
    }

    static int[] findErrorNums(int[] nums){

        int i=0;
        while(i < nums.length){

            int val = nums[i];

            if(nums[i] != nums[val-1]){
                int temp = nums[i];
                nums[i] = nums[val-1];
                nums[val-1] = temp;
            }
            else{
                i++;
            }
        }

        for(int j=0; j<nums.length; j++){
            if(nums[j] != j+1){
                return new int[]{nums[j], j+1};
            }
        }

        return new int[]{-1, -1};
    }
}
