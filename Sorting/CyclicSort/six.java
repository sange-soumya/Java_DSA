// Leetcode : 442.

package Sorting.CyclicSort;
import java.util.*;
public class six {
    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println(findDuplicates(arr));
    }

    static List<Integer> findDuplicates(int[] arr){

        int i = 0;

        while(i < arr.length){

            int val = arr[i];

            if(arr[i] != arr[val-1]){ // you shouldnt write arr[i] != i+1 bcuz if duplicates are their then it will become infinite loop.
                int temp = arr[i]; // temp = 4
                arr[i] = arr[val-1]; // arr[0] = 7
                arr[val-1] = temp; // arr[3] = 4
            }
            else{
                i++;
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int j=0; j<arr.length; j++){
            if((j+1) != arr[j]){
                list.add(arr[j]);
            }
        }

        return list;
    }
}