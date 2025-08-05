package com.palle; 

public class MergeSort {

    
    public static void main(String[] args) {

        // Initialize the array to be sorted
        int arr[] = {7, 9, 2, 5, 14, 0, 1, 3};

        // Call the merge sort function on the entire array (from index 0 to arr.length-1)
        mergesort(arr, 0, arr.length - 1);

        // Print the sorted array
        for (int i : arr) {
            System.out.println(i + " ");
        }
    }

    // Recursive function to divide the array into halves
    public static void mergesort(int[] arr, int left, int right) {

        // Base case: Only divide if the left index is less than the right index
        if (left < right) {
            // Find the middle point to divide the array
            int mid = (left + right) / 2;

            // Recursively sort the left half (from left to mid)
            mergesort(arr, left, mid);

            // Recursively sort the right half (from mid+1 to right)
            mergesort(arr, mid + 1, right);

            // Merge the two sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Function to merge two sorted halves of the array
    public static void merge(int[] arr, int left, int mid, int right) {

        // Calculate sizes of the two subarrays
        int a = mid - left + 1;  // Size of left subarray
        int b = right - mid;     // Size of right subarray

        // Create temporary arrays to hold the data
        int[] leftarray = new int[a];
        int[] rightarray = new int[b];

        // Copy data from original array into temporary left array
        for (int i = 0; i < a; i++)
            leftarray[i] = arr[left + i];

        // Copy data from original array into temporary right array
        for (int j = 0; j < b; j++)
            rightarray[j] = arr[mid + 1 + j];

        // Initial indexes for leftarray (i), rightarray (j), and merged array (k)
        int i = 0, j = 0, k = left;

        // Compare elements from both arrays and merge them in sorted order
        while (i < a && j < b) {
            if (leftarray[i] <= rightarray[j]) {
                arr[k++] = leftarray[i++]; // Copy element from leftarray
            } else {
                arr[k++] = rightarray[j++]; // Copy element from rightarray
            }
        }

        // Copy any remaining elements from leftarray (if any)
        while (i < a)
            arr[k++] = leftarray[i++];

        // Copy any remaining elements from rightarray (if any)
        while (j < b)
            arr[k++] = rightarray[j++];
    }

}
