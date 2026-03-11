// Sorting = sorting the elements in ascending or descending order eg : [1, 2, 3, 4, 5] = asc or [5, 4, 3, 2, 1] = desc.



// Bubble Sort : 

// Bubble Sort also called as Sinking Sort or Exchange Sort.
// Comparing the adjacent elements in every step is called bubble sort.
// The intution behind it is for every pass the greatest element is coming end.  

package Sorting.Bubble;

import java.util.Arrays;

class one{
    public static void main(String[] args) {

        int[] arr = {3, 1, 5, 4, 2};
        BubbleSort(arr);
        System.out.println(Arrays.toString(arr)); // prints [1, 2, 3, 4, 5]

    }

    static void BubbleSort(int[] arr){

        for(int i=0; i<arr.length-1; i++){ // i=0, 1, 2, 3

            for(int j=1; j<arr.length-i; j++){  

                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }
    }
}


// Complexity of Bubble Sort : 
// Space Complexity : O(1) here no extra space is required i.e; copying the array etc not required.

// Time Complexity  : O(n^2) = Worst case, O(n) = Best case.

// Best Case : Array is sorted like arr = [1, 2, 3, 4, 5] 
// for this if i = 0 then j=1 to j<arr.length-i => j<5-0 => j<4 => j<=4 so here it wont swap and if we put condition like swap = false after the i loop and if swap happens swap = true inside if condn. (code is in two.java)

// Worst Case : 
// in the worst case like  arr = [5, 4, 3, 2, 1]
// in the 1st pass it takes 4 swaps i.e : [N-1]
// in the 2nd pass it takes 3 swaps i.e : [N-2]
// in the 3rd pass it takes 2 swaps i.e : [N-3]
// in the 4th pass it takes 3 swaps i.e : [N-4]
// So, [N-1] + [N-2] + [N-3] + [N-4] = 4N-[1+2+3+4] = 4N-[N*[N+1]/2] = 4N-[[N^2+N]/2] = 8N-N^2-N/2 = O(N^2).