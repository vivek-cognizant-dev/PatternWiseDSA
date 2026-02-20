package slidingWindow;

import java.util.ArrayList;
import java.util.List;

//first negative number in every window size
public class firstNegativeNumber {
    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        System.out.println(bruteFirstNegative(arr,k));
    }

    public static List<Integer> bruteFirstNegative(int[] arr , int k){
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length - k; i++) {
            for (int j = i; j < i + k; j++) {
                if (arr[j] < 0){
                    list.add(arr[j]);
                    break;
                }
            }
        }
        return list;

    }

    public static List<Integer> firstNegative(int[] arr, int k){
        List<Integer> list = new ArrayList<>();
        int j = 0;
        int i = 0;
        while (j < arr.length){

        }
        return list;
    }
}
