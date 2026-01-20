package org.example;

import java.util.Arrays;

public class ThreeSumClosest {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 6, 7};
        int target =1;
         Arrays.sort(nums);
        int sum = 0;
        int preTemp = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate values for i
            //if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            if(i == 0){

                preTemp = nums[i] + nums[left] + nums[right];
                sum = nums[i] + nums[left] + nums[right];;
                preTemp = target - preTemp>0?target - preTemp : -1*(target - preTemp) ;
                System.out.println("preTemp..........."+preTemp);

            }


            while (left < right) {
                System.out.println("Index.... Left:- "+ i +" Middle:- "+ left +" Right:- "+ right);
                int temp = nums[i] + nums[left] + nums[right];
                temp = target - temp>0?target - temp : -1*(target - temp) ;
                if (temp  < preTemp) {
                    System.out.println("temp..........."+temp);
                    sum = nums[i] + nums[left] + nums[right];
                    preTemp = temp;

//                    // Skip duplicates for left and right
//                    while (left < right && nums[left] == nums[left + 1]) left++;
//                    while (left < right && nums[right] == nums[right - 1]) right--;
//
//                    left++;
//                    right--;
                }else if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                }
            }
        }
        System.out.println("Sum..........."+sum); ;
    }
}
