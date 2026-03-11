package Sorting.CyclicSort;

public class five {
    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 2, 2};
        System.out.println(findDuplicate(arr));
    }

    static int findDuplicate(int[] nums) {
        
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

        int a = 0;
        for(int j=0; j<nums.length; j++){
            if(nums[j] != j+1){
                a = nums[j];
            }
        }

        return a;
    }
}