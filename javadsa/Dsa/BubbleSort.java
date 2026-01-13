public class BubbleSort {
     int[] arr;
     int n;
     BubbleSort(int[] arr, int n) {
        this.arr = arr;
        this.n = n;
     }
     void swap(int i ,int j) {
        int temp =i;
        i=j;
        j=temp;
     }
     int[] bubbleSort() {
        for (int i=n-1; i>1; i--) {
            for (int j=0;j < i;j++){
                if(arr[j]>arr[j+1]) {
                     int temp = arr[j];
                     arr[j] = arr[j+1];
                     arr[j+1] = temp;
                }
            }
        }
        return arr;
     }
}
// BubbleSort is a class that implements the bubble sort algorithm.
// It takes an array of integers and its size as input.
// The class contains a method called bubbleSort that sorts the array in ascending order using the bubble sort algorithm.
// The swap method is used to swap two elements in the array.
// The bubbleSort method iterates through the array multiple times, comparing adjacent elements and swapping them if they are in the wrong order.
// The process is repeated until the array is sorted.
// The sorted array is returned as output.
// The time complexity of the bubble sort algorithm is O(n^2) in the worst and average case, and O(n) in the best case when the array is already sorted.
// The space complexity is O(1) as it only requires a constant amount of additional space for the temporary variable used in swapping.
// The bubble sort algorithm is not a stable sort, as it may change the relative order of equal elements in the array.
// It is also not an in-place sort, as it requires additional space for the temporary variable used in swapping.
// The bubble sort algorithm is not suitable for large datasets as it is inefficient compared to other sorting algorithms like quicksort or mergesort.
// However, it is simple to understand and implement, making it a good choice for educational purposes or small datasets.
// The bubble sort algorithm is a comparison-based sorting algorithm that repeatedly steps through the list, compares adjacent elements and swaps them if they are in the wrong order. 
// The pass through the list is repeated until the list is sorted. The algorithm gets its name from the way larger elements "bubble" to the top of the list.
// The bubble sort algorithm is a simple sorting algorithm that works by repeatedly stepping through the list, comparing adjacent elements and swapping them if they are in the wrong order. 
// The algorithm continues to iterate through the list until no swaps are needed, indicating that the list is sorted.
// The bubble sort algorithm is not the most efficient sorting algorithm, but it is easy to understand and implement.