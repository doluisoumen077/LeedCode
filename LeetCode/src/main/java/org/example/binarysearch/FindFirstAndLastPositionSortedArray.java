package org.example.binarysearch;

import java.util.Arrays;

public class FindFirstAndLastPositionSortedArray {
    public static void main(String[] args) {
        int target = 2;
        int[] nums = new int[]{2,2};
        int[] result = new int[]{-1, -1};
        int low = 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low + (high - low) / 2;

            if(target == nums[mid]){
                int left = 1;
                int right = 1;
                while((mid-left+1>0 && nums[mid-left] == nums[mid]) || (mid+right-1<nums.length-1 && nums[mid+right] == nums[mid] ) ){
                    if(mid-left+1>0 && nums[mid-left] == nums[mid]){
                        left++;
                    }
                    if(mid+right-1<nums.length-1 && nums[mid+right] == nums[mid]) {
                        right++;
                    }
                }
                result[0] = mid-left+1;
                result[1] = mid+right-1;
                break;
            } else if(target<nums[mid]){
                high = mid - 1;

            }else {
                low = mid + 1;
            }


        }
        System.out.println("Result....... " + Arrays.toString(result));

    }
}
