package org.example.pointers;

import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        int[] nums = new int[]{3,2,2,3};
        int k = 3;
        Arrays.sort(nums);
        int write = 0;
        for (int read = 0; read < nums.length; read++){
            if ( nums[read] != k) {
                nums[write] = nums[read];
                write++;
            }
        }
        System.out.println(write);
    }
}
