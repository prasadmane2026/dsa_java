package arrays.easy;

import java.util.Scanner;

class CheckArraySortedAndRotated {
    public static boolean checkArray(int[] nums) {
        int count = 0;
        for(int i =0 ; i < nums.length-1; i++){

            if(nums[i] > nums[i+1]){
                count++;
            }

            if(count == 0 && nums[0] > nums.length-1){
                return  true;
            }

            if(count == 0){
                return  true;
            }
        }

        return  false;
    }


// This Corrected Version of code 
    public static void checkSortedAndRotated(int[] nums){
        int count = 0;

        for(int i = 0; i<nums.length; i++){

            if(nums[i] > nums[(i+1) % nums.length]){

                count++;

                if(count > 1){
                    return false;
                }
            }
        }
        return true;
    }


    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  a length : ");
        int length = sc.nextInt();
        int[] nums = new int[length];

        for (int i = 0; i<nums.length; i++){
            System.out.print("Value for index " + i + ": ");
            nums[i] = sc.nextInt();
        }

        boolean result = checkArray(nums);
        System.out.println(result);

    }
}



















