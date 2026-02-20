package prefixSum;

import java.util.Arrays;

public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {5,6,3,1,5,3};
        System.out.println(Arrays.toString(calculatePrefixSum(arr)));
    }

    public static int[] calculatePrefixSum(int[] arr){
        int[] prefixArr = new int[arr.length];
        prefixArr[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefixArr[i] = prefixArr[i-1] + arr[i];
        }
        return prefixArr;
    }
}
