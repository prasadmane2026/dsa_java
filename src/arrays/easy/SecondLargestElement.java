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
        int second_smallest = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest) {
                second_smallest = largest;

                largest = arr[i];
            }
        }
         return second_smallest;
    }
}
