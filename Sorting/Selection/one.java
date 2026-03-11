// Selection Sort : 
// select an element and put it at its correct index.
// Select the largest element in an array and put it at its correct position i.e last.
// or select the smallest element in an array ans put it at its correct position i.e first.

// This code is selecting largest and putting last.
package Sorting.Selection;

import java.util.Arrays;

public class one {
    public static void main(String[] args) {

        int[] arr = {5, 4, 3, 2, 1};

        fun(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void fun(int[] arr){

        int max = 0;

        for(int i=0; i<arr.length; i++){
            max = 0;
            for(int j=1; j<arr.length-i; j++){
                if(arr[j] > arr[max]){
                    max = j;
                }
            }

            Selection(arr, max, arr.length-i-1);
        }
    }

    static void Selection(int[] arr, int max, int last_index){

        int temp = arr[max];
        arr[max] = arr[last_index];
        arr[last_index] = temp;

    }
}


// first (N-1) comparisions, (N-2) comparisions, (N-3) comparisions, (N-4) comparisions ----- 0
// 0 + 1 + 2 + --- +(N-1) = [(N-1) * (N-1+1)] / 2 = [(N-1)(N)]/2 = [N^2 - N]/2 = O(N^2). 
// Best case : O(n^2)
// Worst case : O(n^2)