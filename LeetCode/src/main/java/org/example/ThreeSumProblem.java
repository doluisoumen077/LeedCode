package org.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSumProblem {
    /*Given an integer array nums,
    return all the triplets [nums[i], nums[j], nums[k]]
    such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
    Notice that the solution set must not contain duplicate triplets.
    Input: nums = [-1,0,1,2,-1,-4]
    Output: [[-1,-1,2],[-1,0,1]]*/
    public static void main(String[] args) {
        int[] nums = new int[]{-1,0,1,2,-1,-4};
        Arrays.sort(nums);
        System.out.println(nums.length);
        ArrayList<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i<nums.length-2;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i+1;
            int right = nums.length-1;

            while(left<right ){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0){
                    result.add(Arrays.asList(i,left,right));
                    left++;
                    right--;
                }else if (sum < 0 ) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

    }
}
