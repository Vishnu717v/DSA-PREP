package com.searching;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 7;

        // Using linearSearch2 (returns index)
        int index = linearSearch2(arr, target);
        if (index != -1) {
            System.out.println("Element found is " + arr[index] + " at index " + index);
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }

        // Using linearSearch (returns element)
        int element = linearSearch(arr, target);
        if (element != Integer.MIN_VALUE) {
            System.out.println("Element found: " + element);
        } else {
            System.out.println("Element " + target + " not found.");
        }

        // Using linearSearch3 (returns true/false)
        boolean exists = linearSearch3(arr, target);
        System.out.println("Does " + target + " exist in the array? " + exists);
    }

    // Returns true if found, false otherwise
    public static boolean linearSearch3(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        for (int element : arr) {
            if (element == target) {
                return true;
            }
        }
        return false;
    }

    // Returns the element if found, Integer.MIN_VALUE otherwise
    public static int linearSearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return Integer.MIN_VALUE;
        }
        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
        return Integer.MIN_VALUE;
    }

    // Returns the index if found, -1 otherwise
    public static int linearSearch2(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if (element == target) {
                return i;
            }
        }
        return -1;
    }
}