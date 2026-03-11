package Sorting.Insertion;
import java.util.*;
public class one {
    public static void main(String[] args) {

        int[] arr = {5, 3, 4, 1, 2};
        fun(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void fun(int[] arr){

        for(int i=0; i<=arr.length-2; i++){
            for(int j=i+1; j>0; j--){
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else{
                    break;
                }
            }
        }
    }
}

// Worst case : O(N^2) like [5, 4, 3, 2, 1]
// 1 comparision or a swap, 2 comparision or a swap, 3 comparision or a swap, 4 comparision or a swap so, 1, 2, 3, (N-1) => (N^2) = O(N^2).
// Best case : O(N) like eg: [1, 2, 3, 4, 5] do dry run you will come to know why it is O(N).