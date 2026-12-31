package com.searching;

public class Leetcode_1295 {
    public static void main(String[] args) {
        int[] arr={23,444,555,6666,777777};
        int ans=findNumbers(arr);
        System.out.println(ans);
    }
        public static int findNumbers(int[] nums) {
            int count=0;
            for(int i=0;i<nums.length;i++){
                int c=0;
                while(nums[i]!=0){
                    nums[i]=nums[i]/10;
                    c++;
                }
                if(c%2==0){
                    count++;
                }
            }
            return count;
        }

}
