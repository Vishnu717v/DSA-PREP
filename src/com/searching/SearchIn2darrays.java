package com.searching;

import java.util.Arrays;

public class SearchIn2darrays {
    public static void main(String[] args) {
        int[][] arr={
                {23,4,5},{17,11,18,2},{1,2,3,4,5},{11,1}};
        int target=17;
        int[] ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(min(arr));
        System.out.println(max(arr));
    }
    public static int[] search(int[][] arr, int target){
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
    public static int max(int[][] arr){
        int max=Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
        }
        return max;
    }
    public static int min(int[][] arr){
        int min=Integer.MAX_VALUE;
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]<min){
                    min=arr[i][j];
                }
            }
        }
        return min;
    }
}
