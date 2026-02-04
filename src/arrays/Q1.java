package arrays;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Q1 {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        //Find the Element with Maximum Frequency/Most repeating, Here 3 repeating 4 times
        int[] arr = {1, 3, 2, 1, 4, 1, 3, 3, 3};
//        foo1(arr);

        foo3(arr);

    }

    //T-O(n),S-O(n)
    public static void foo1(int arr[]) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxElement = 0;
        int maxCount = 0;
        for (int i : arr) {
            map.put(i, map.get(i) != null ? map.get(i) + 1 : 1);
            if (map.get(i) > maxCount) {
                maxElement = i;
                maxCount = map.get(i);
            }
        }
        System.out.println("Most repeating element :: " + maxElement);
        System.out.println("Most repeating element count:: " + maxCount);
    }


    //T-O(n),S-O(1)
    public static void foo2(int arr[]) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxElement = -1;
        int maxCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (maxCount == 0) {
                //start fresh
                maxElement = arr[i];
                maxCount = 1;
            } else if (arr[i] == maxElement) {
                maxCount = maxCount + 1;
            } else {
                maxCount = maxCount - 1;
            }
        }
        System.out.println("Most repeating element :: " + maxElement);
    }

    //T-O(n),S-O(1)
    public static void foo3(int arr[]) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxElement = arr[0];
        int maxCount = 1;
        for (int i = 1; i < arr.length; i++) {
            if(maxCount==0){
                maxElement=arr[i];
                maxCount=1;
            }
            else if (arr[i] == maxElement) {
                maxCount = maxCount + 1;
            } else {
                maxCount = maxCount - 1;
            }
        }
        System.out.println("Most repeating element :: " + maxElement);
    }
}

