// Best case time complexity = O(n)
package Sorting.Bubble;
import java.util.Arrays;

class two{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        BubbleSort(arr);
        System.out.println(Arrays.toString(arr)); // prints [1, 2, 3, 4, 5]

    }

    static void BubbleSort(int[] arr){
         
        boolean swap;

        for(int i=0; i<arr.length-1; i++){
            swap = false;

            for(int j=1; j<arr.length-i; j++){

                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swap = true;
                }
            }

            if(swap == true){
                break;
            }
        }
    }
}
