package arrays.easy;

import java.util.Scanner;

public class FindLargestElement {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("array length: ");
        int length = sc.nextInt();

        int[] arr = new int[length];

        for(int i = 0; i < arr.length; i++){
            System.out.print("Value for index " + i + ": ");
            arr[i] = sc.nextInt();
        }
        int result = findLargest(arr);
        System.out.println("Largest Elem in array : " + result);
    }

    public static int  findLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){

            if(arr[i] > largest){

                largest = arr[i];
            }
        }
        return  largest;
    }

}
