package org.example.pointers;

public class TrappingRainWater {
    public static void main(String[] args) {
        int[] height = new int[]{5,4,1,2};
        int left = 0;
        int bigleft = 0;
        int bigright = height.length-1;
        int right = height.length-1;
        int unit = 0;
        while (left < right){
            if(height[left] > height[bigleft]){
                int tempUnit = (height[bigleft] * (left - bigleft ));
                if (tempUnit!=0){
                unit = unit + tempUnit;
                for (int i = bigleft; i < left; i++){
                    unit = unit - height[i];
                }

                }
                bigleft = left;

            }


            if(height[right]>height[bigright]){
                int tempUnit = (height[bigright] * (bigright - right ));
                unit = unit + tempUnit;
                if (tempUnit!=0) {
                    for (int i = bigright; i > right; i--) {
                        unit = unit - height[i];
                    }
                }
                bigright = right;

            }
            if(height[bigleft]>height[bigright])
                right--;
            else
                left++;


        }
        if (height[bigleft]>height[bigright]){
            int tempUnit = height[bigright] * (bigright - bigleft);
            unit = unit + tempUnit;
            if (tempUnit!=0) {
                for (int i = bigright; i > bigleft; i--) {
                    unit = unit - height[i];
                }
            }
        }else {
            int tempUnit = height[bigleft] * (bigright - bigleft);
            unit = unit + tempUnit;
            if (tempUnit != 0) {
                for (int i = bigleft; i < bigright; i++) {
                    unit = unit - height[i];
                }
            }
        }
        System.out.println("unit "+unit);
    }
}
