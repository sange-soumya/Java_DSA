// Cyclic Sort : 
// when given range from 1 to n in question use cyclic sort.
//  [3, 5, 1, 4, 2] if we sort it then [1, 2, 3, 4, 5]. Time Complexity = O(N).

package Sorting.CyclicSort;

import java.util.Arrays;

public class one {
    public static void main(String[] args) {
        
        int[] arr = {3, 5, 1, 4, 2};

        for(int i=0; i<arr.length; i++){

            if(arr[i] != arr[arr[i]-1]){

                int val = arr[i]-1;

                int temp = arr[i];
                arr[i] = arr[val];
                arr[val] = temp;
            }

        }

    }

}