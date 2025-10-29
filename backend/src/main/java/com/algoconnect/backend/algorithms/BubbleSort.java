package com.algoconnect.backend.algorithms;

import java.util.Arrays;

public class BubbleSort implements Algorithm {
    @Override
    public Object execute(Object input) {
        // Expect input to be int[] or Integer[]
        if (input instanceof int[]) {
            int[] arr = (int[]) input;
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
            return arr;
        } else if (input instanceof Integer[]) {
            Integer[] arr = (Integer[]) input;
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
            return arr;
        }
        return null;
    }

    public static void main(String[] args) {
        int[] a = { 5, 2, 9, 1, 5, 6 };
        BubbleSort s = new BubbleSort();
        int[] out = (int[]) s.execute(a);
        System.out.println(Arrays.toString(out));
    }
}
