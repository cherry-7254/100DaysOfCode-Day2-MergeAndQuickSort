package com.palle;
public class QuickSort {

    // Main method
    public static void main(String[] args) {
        int[] arr = {7, 3, 1, 9, 5, 2, 8};
        
        quickSort(arr, 0, arr.length - 1);
        
        // Print sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // Function to perform quick sort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition the array and get pivot index
            int pivotIndex = dividearray(arr, low, high);
            
            // Recursively sort left and right subarrays
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // Partition function to place pivot at correct position
    public static int dividearray (int[] arr, int low, int high) {
        int pivot = arr[high];  // Choosing last element as pivot
        int i = low - 1;        // Index for smaller elements

        for (int j = low; j < high; j++) {
            // If current element is smaller than pivot
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot at the correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // Return pivot index
    }
}

