package com.misha.spring;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int start = 3;
        int end = 7;
        int arr1start = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > start && arr[i] < end) {
                count++;
            }
        }

        int[] arr1 = new int[count];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > start && arr[i] < end) {
                arr1[arr1start] = arr[i];
                arr1start++;
            }
        }
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
    }
}