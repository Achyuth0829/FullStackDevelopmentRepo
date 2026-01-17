package com.gentech.programs;

public class SecondHalfOfCharArray {

    public static void printSecondHalf(char[] arr) {
        int mid = arr.length / 2;

        System.out.println("Second half of char array:");
        for (int i = mid; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }


    public static void main(String[] args) {

        char[] ch = {'G', 'E', 'N', 'T', 'E', 'C', 'H'};

        printSecondHalf(ch);
    }
}
