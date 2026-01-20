package org.example.binarysearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountAndSay {
    public static void main(String[] args) {
        int n = 5;
        int flag = 1;
        String  result = "1";
        while(flag<n){
            String[] input = result.split(" ");
            result = "";
            int count = 1;
            for(int i = 0; i <input.length; i++){
                if(i<input.length-1 && input[i].equals(input[i+1])){
                    count++;
                }else {
                    if(result.isEmpty())
                        result = count + " " + input[i];
                    else
                        result = result + " " + count + " " + input[i];
                    count = 1;
                }
            }
            System.out.println("result....... " + result);
            flag++;
        }
        System.out.println(result.replace(" ",""));

    }

}
