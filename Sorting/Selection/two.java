// This code is for picking a smallest number and putting in the first.
package Sorting.Selection;

import java.util.Arrays;

public class two {
    public static void main(String[] args) {

        int[] arr = {4, 5, 1, 2, 3};
        fun(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void fun(int[] arr){
    
        for(int i=0; i<arr.length; i++){

            int min = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }

            Selection(arr, min, i);
        }
    }

    static void Selection(int[] arr, int min, int first){
        
        
        int temp = arr[min];
        arr[min] = arr[first];
        arr[first] = temp;
    } 
}

