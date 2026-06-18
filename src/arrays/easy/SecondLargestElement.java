package arrays.easy;

import java.util.Scanner;

public class SecondLargestElement {
    public static   void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Array length: ");
        int length = sc.nextInt();

        int[] arr = new int[length];

        for(int i = 0; i< arr.length; i++){

            System.out.print("Enter a elem for index " + i + ": ");

            arr[i] = sc.nextInt();
        }

        int result = findElem(arr);
        System.out.println("Second Largest elem is : " + result);
    }

    public  static  int  findElem(int[] arr){

        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest) {
                
                second_largest = largest;
                largest = arr[i];
                
            }else if(nums[i] > second_largest && nums[i] != largest){
                second_largest = nums[i];
            }
        }
         return second_largest;
    }
}
