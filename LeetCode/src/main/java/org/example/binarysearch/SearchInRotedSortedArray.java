package org.example.binarysearch;

import java.util.Arrays;

public class SearchInRotedSortedArray {
    public static void main(String[] args) {
        int target = 1;
        int[] nums = new int[]{3,1};
        int low = 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low + (high - low) / 2;

            if(target == nums[mid]){
                System.out.println("Result....... "+mid);
                break;
            }else {
                if(nums[low]<=nums[mid]){
                    if(nums[low]<=target && target<=nums[mid]){
                        high = mid - 1;
                    }else {
                        low = mid + 1;
                    }
                } else  {
                    if(target>=nums[mid] && target<=nums[high]){
                        low = mid + 1;
                    }else {
                        high = mid - 1;
                    }
                }
            }

        }
        System.out.println("Result....... "+-1);

    }
}
