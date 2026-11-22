/*
 *	Author:  Cian Byrne
 *  Date: 11/20/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {

public static void toStringArray(int[] arr) {
        int i=0;
        while (i < arr.length) {
            System.out.println(arr[i]);
            i =i+1;
        }}


public static int getArrayAverage(int[] arr) {
        int i = 0;
        int sum = 0;
        while (i < arr.length) {
            sum = sum + arr[i];
            i = i+1;
        }
        		return sum/arr.length;
    }


public static int getArrayMax(int[] arr) {
        int max = arr[0];
        int i = 1;
        while (i < arr.length) {
            if (arr[i] > max) {
                max = arr[i]; }
            i = i+1;
        }
        	return max;
    }


public static int getArrayMin(int[] arr) {
        int min = arr[0];
        int i = 1;
        while (i < arr.length) {
            if (arr[i] < min) {
                min = arr[i];
            }
            i = i + 1;
        }
        return min;
    }


    
	
	
	
public static void main(String[] args) {
        int[] numbers = new int[100];
        int i = 0;
        while (i < numbers.length) {
            numbers[i] = (int)(Math.random()*100)+1;
            i =i+1;
        }

        
		toStringArray(numbers);
		int max = getArrayMax(numbers);
        int min = getArrayMin(numbers);
        int avg = getArrayAverage(numbers);

System.out.println("The maximum of 100 random numbers is: " + max);
System.out.println("The minimum of 100 random numbers is: " + min);
System.out.println("The average of 100 random numbers is: " + avg);
    }
}
