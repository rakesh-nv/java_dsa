package prepInsta;

import Collections.list.arraylistDemo;
import LeetCode.findOriginaltypo;
import strings.arr;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

public class array {
    public static void main(String[] args) {

        // int[] arr = { 10, 30, 40, 20, 10, 20, 50, 10 };
        // System.out.println(largestElementInAnArray(arr));
        // System.out.println(smallestElementInAArray(arr));
        // System.out.println(secontSmallestInAnArray(arr));
        // System.out.println(sumOfElements(arr));
        // int[] res = reverseAnArray(arr);
        // for (int i : res) {
        // System.out.print(i + " ");
        // }

        // int[] res = halfsort(arr);
        // for (int i : res) {
        // System.out.print(i + " ");
        // }

        Integer[] arrList = { 10, 20, 10, 10, 20, 30, 30, 30, 30, 0 };

        List<Integer> list = Arrays.asList(arrList);
        System.out.println(sortBasedOnFrequencyAndValue(list));

        // int[] res = findDublicatesInAnArray(arr);
        // for (int i : res) {
        // System.out.print(i+" ");
        // }

        // int[] arr1 = { 1, 2, 3, 4, 5 };
        // int[] arr2 = { 6, 7, 8, 9, 10 };
        // int[] res = mergeSortedArray(arr1, arr2);

        // for (int i : res) {
        // System.out.print(i + " ");
        // }

        // maxTwoSum(arr);

        // int[] days = {7, 1, 5, 3, 6, 4};
        // bestTimeToSellStock(days );

        // int[] A = { 121, 2322, 54545, 999990 };
        // longestPalendromInAnArray(A);

        // distinctElementInAnArry(arr);

        // int arr1[] = { 1, 2, 6, 3, 7 };
        // int arr2[] = { 10, 7, 45, 3, 7 };
        // minimumProductOfTwoWectors(arr1, arr2);
        // int arr1[] = { 10, 51, 3, 43, 6 };
        // int arr2[] = { 80, 71, 29, 6 };
        // disJointSetOrNot(arr1, arr2);

        // int arr1[] = { 11, 10, 13, 21, 30, 70 };
        // int arr2[] = { 11, 30, 70, 10 };

        // subsetOrNot(arr1,arr2);

        // int[] arr = { 100, 2, 70, 12, 90 };

        // rankOfNumb(arr);

        // rotateAnArray(arr, 2);

    }

    public static Integer largestElementInAnArray(int[] arr) {

        int max = Integer.MIN_VALUE;
        for (int i : arr) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }

    public static Integer smallestElementInAArray(int[] arr) {

        int min = Integer.MAX_VALUE;
        for (int i : arr) {
            if (i < min) {
                min = i;
            }
        }
        return min;
    }

    public static Integer secontSmallestInAnArray(int[] arr) {
        int smallest = Integer.MAX_VALUE; // 12 ,1,
        int secontSmallest = Integer.MAX_VALUE; // 244665, 13,10,

        for (int i : arr) {
            if (i < smallest) {
                secontSmallest = smallest;
                smallest = i;
            } else if (secontSmallest > i) {
                secontSmallest = i;
            }
        }
        return secontSmallest;
    }

    public static Integer sumOfElements(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        return sum;
    }

    public static int[] reverseAnArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }

    public static int[] halfsort(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length / 2; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

            for (int j = arr.length / 2; j < arr.length - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    public static List<Integer> sortBasedOnFrequencyAndValue(List<Integer> list) {

        // Step 1: Count frequency
        HashMap<Integer, Integer> mapCount = new HashMap<>();
        for (int num : list) {
            mapCount.put(num, mapCount.getOrDefault(num, 0) + 1);
        }

        System.out.println(mapCount);
        // Step 2: Sort using custom comparator
        list.sort((a, b) -> {
            System.out.println(a + " " + mapCount.get(a) + " " + b + " " + mapCount.get(b));
            int freqA = mapCount.get(a);
            int freqB = mapCount.get(b);

            if (freqA != freqB) {
                return freqB - freqA; // frequency ascending
            } else {
                return b - a; // value ascending (change if needed)
            }
        });
        return list;
    }

    public static int[] findDublicatesInAnArray(int[] arr) {
        
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int i = 0; i < arr.length - 1; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        // System.out.print(map+" ");

        ArrayList<Integer> dublicate = new ArrayList<Integer>();

        for (Integer i : map.keySet()) {
            if (map.get(i) == 2) {
                dublicate.add(i);
            }
        }

        int[] newArr = new int[dublicate.size()];

        for (int i = 0; i < dublicate.size(); i++) {
            newArr[i] = dublicate.get(i);
        }

        System.out.println(dublicate);

        return newArr;
    }
    
    public static int[] mergeSortedArray(int[] arr1, int[] arr2) {

        // return IntStream.concat(Arrays.stream(arr1),
        // Arrays.stream(arr2)).sorted().toArray();

        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] newArr = new int[n1 + n2];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                newArr[k] = arr1[i];
                i++;
            } else {
                newArr[k] = arr2[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            newArr[k] = arr1[i];
            i++;
            k++;
        }

        while (j < n2) {
            newArr[k] = arr2[j];
            j++;
            k++;
        }

        return newArr;
    }



    public static void maxTwoSum(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i; j++) {
                if (arr[i] + arr[j] > max) {
                    max = arr[i] + arr[j];
                    System.out.println(arr[i] + " " + arr[j]);
                }
            }
        }
        System.out.println(max);
    }

    public static void add(int a, int b) {
        System.out.println(a);
    }

    public static void longestPalendromInAnArray(int[] arr) {

        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (isPalendrom(arr[i])) {
                largest = Math.max(largest, arr[i]);
            }
        }

        System.out.println(largest);
    }

    public static boolean isPalendrom(int n) {
        int temp = n;
        int res = 0;
        while (n != 0) {
            int rem = n % 10;
            res = res * 10 + rem;
            n /= 10;
        }
        return res == temp;
    }

    public static void distinctElementInAnArry(int[] arr) {
        // Set<Integer> set = new HashSet<Integer>();

        // for (Integer i : arr) {
        // set.add(i);
        // }
        // System.out.println(set.size());

        int distinct = 0;
        int repeting = 0;
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        System.out.println(map);
        for (int i : map.values()) {
            if (i == 1) {
                distinct++;
            } else {
                repeting++;
            }

        }
        System.out.println("Dintinct elements : " + distinct);
        System.out.println("Repeting elements : " + repeting);
    }

    public static void minimumProductOfTwoWectors(int[] arr1, int[] arr2) {

        for (int i = 0; i < arr1.length; i++) {
            for (int j = i + 1; j < arr1.length; j++) {
                if (arr1[i] > arr1[j]) {
                    int temp = arr1[i];
                    arr1[i] = arr1[j];
                    arr1[j] = temp;
                }
            }
        }

        for (int i = 0; i < arr1.length; i++) {
            for (int j = i + 1; j < arr1.length; j++) {
                if (arr2[i] < arr2[j]) {
                    int temp = arr2[i];
                    arr2[i] = arr2[j];
                    arr2[j] = temp;
                }
            }
        }
        int product = 0;
        for (int i = 0; i < arr1.length; i++) {
            product += arr1[i] * arr2[i];
        }

        for (int i : arr1) {
            System.out.print(i);
        }
        System.out.println();
        for (int i : arr2) {
            System.out.print(i);
        }

        System.out.println();
        System.out.println(product);

    }

    public static void disJointSetOrNot(int[] arr1, int[] arr2) {
        boolean disjoint = true;
        for (int i : arr1) {
            for (int j : arr2) {
                if (i == j) {
                    disjoint = false;
                }
            }
        }
        System.out.println(disjoint);
    }

    public static void subsetOrNot(int[] arr1, int[] arr2) {
        boolean subset = false;
        for (int i : arr1) {
            for (int j : arr2) {
                if(i==j){
                    subset = true;
                    break;
                }
            }
        }
    }

    public static void rankOfNumb(int[] arr) {

        // Make a copy, DO NOT use arr directly
        int[] newArr = Arrays.copyOf(arr, arr.length);

        // Sort the copy
        Arrays.sort(newArr);

        // Find rank for each element
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < newArr.length; j++) {
                if (arr[i] == newArr[j]) {
                    arr[i] = j + 1; // rank is index+1
                    break;
                }
            }
        }
        // Print ranks
        for (int r : arr) {
            System.out.print(r + " ");
        }
    }

    public static void rotateAnArray(int[] arr, int k) {
        k = k % arr.length;
        reverse(arr, 0, arr.length - 1);
        reverse(arr, k + 1, arr.length - 1);
        reverse(arr, 0, k);

    }

    public static void reverse(int[] arr, int start, int end) {

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // int[] arr = { 100, 2, 70, 12, 90 };
    // 90, 12, 70, 2, 100
    // 90, 12, 70 , 100 ,2
    // 70 12 , 90, 100,2

}
