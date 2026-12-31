package com.searching;

public class SearchInRange {
    public static void main(String[] args) {
        int arr[]={18,11,2,3,4,5,17,7};
        int target=17;
        int ans=linearSearch(arr,target,2,7);
        if (ans != -1) {
            System.out.println("Element found is " + arr[ans] + " at index " + ans);
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }

    }


        public static int linearSearch(int[] arr, int target,int start,int end) {
            if (arr == null || arr.length == 0) {
                return -1;
            }
            for (int i = start; i <= end; i++) {
                int element = arr[i];
                if (element == target) {
                    return i;
                }
            }
            return -1;
        }

}

