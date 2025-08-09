package org.example.arraysProbs;

import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] arr = {2,13,5,16};
        System.out.println(Arrays.toString(Arrays.stream(arr).sorted().toArray()));
    }
}
