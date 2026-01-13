public class SelectionSort {
    int[] arr;
    int n;
    SelectionSort(int[] arr,int n)
    {
        this.arr = arr;
        this.n = n;
    }
     
    int[] selectionSort(){
        for(int i=0;i<n;i++){
        int min = i;
        for(int k=i;k<n;k++)
        {
            if(arr[min]<arr[k])
                 min = k;
            }
            if(min!=i){
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min] = temp;
            }
        }
        return arr;
    }
}
//doucmention for selection sort alogorithm
// Selection sort is a simple and intuitive sorting algorithm that works by repeatedly selecting the smallest (or largest) element from the unsorted portion of the array and moving it to the sorted portion.
// It is an in-place comparison-based sorting algorithm that has a time complexity of O(n^2) in the worst and average case, and O(n) in the best case when the array is already sorted.
// The space complexity is O(1) as it only requires a constant amount of additional space for the temporary variable used in swapping.
// Selection sort is not a stable sort, as it may change the relative order of equal elements in the array. It is also not an in-place sort, as it requires additional space for the temporary variable used in swapping.
// Selection sort is not suitable for large datasets as it is inefficient compared to other sorting algorithms like quicksort or mergesort. However, it is simple to understand and implement, making it a good choice for educational purposes or small datasets.
// The selection sort algorithm is a comparison-based sorting algorithm that divides the input array into two parts: a sorted part and an unsorted part.
// The algorithm repeatedly selects the smallest (or largest) element from the unsorted part and moves it to the end of the sorted part.
// The process is repeated until the entire array is sorted. The selection sort algorithm is not the most efficient sorting algorithm, but it is easy to understand and implement.
// It is also not a stable sort, as it may change the relative order of equal elements in the array. The selection sort algorithm is not suitable for large datasets as it is inefficient compared to other sorting algorithms like quicksort or mergesort. However, it is simple to understand and implement, making it a good choice for educational purposes or small datasets.
// The selection sort algorithm is a simple sorting algorithm that works by repeatedly selecting the smallest (or largest) element from the unsorted portion of the array and moving it to the sorted portion.
// The algorithm divides the input array into two parts: a sorted part and an unsorted part. The sorted part is built up from left to right, while the unsorted part is reduced from left to right.
// The selection sort algorithm is not the most efficient sorting algorithm, but it is easy to understand and implement. It is also not a stable sort, as it may change the relative order of equal elements in the array. The selection sort algorithm is not suitable for large datasets as it is inefficient compared to other sorting algorithms like quicksort or mergesort. However, it is simple to understand and implement, making it a good choice for educational purposes or small datasets.
// The selection sort algorithm is a comparison-based sorting algorithm that divides the input array into two parts: a sorted part and an unsorted part.

