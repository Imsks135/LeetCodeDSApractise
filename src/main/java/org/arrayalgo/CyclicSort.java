package org.arrayalgo;

import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int[] nums = new int[]{3,2,5,4,1};
        cycliSort(nums);
        System.out.println(Arrays.toString(nums));
        int[] nums1 = new int[]{6,1,4,2,5,3};
        cycliSort(nums1);
        System.out.println(Arrays.toString(nums1));
    }
    public static void cycliSort(int[] nums) {
        int i = 0;
        while(i< nums.length){
            int correct = nums[i]-1; //finding correct index for number in range [1-n]
            // use index as nums[i] for number in range [0-n]
            if(nums[i]>0 && nums[i]<= nums.length && nums[i]!=nums[correct]){
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else {
                i++;
            }
        }
    }
}
