package slidingWindow;

public class maximumSubArryOfSizeK {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int k = 4;
        System.out.println(maxSubArray(arr,k));
    }

    public static int maxSubArray(int[] arr, int k){

        int window_sum = 0;
        int max = Integer.MIN_VALUE;
        int j = 0;
        int i = 0;
        while (j < arr.length){
            window_sum = window_sum + arr[j];
            if (j-i+1 < k){
                j++;
            } else if (j-i+1 == k){
                max = Math.max(max, window_sum);
                window_sum = window_sum - arr[i];
                i++;
                j++;
            }
        }
        return max;

//        int sum = 0;
//        int windowSum = 0;
//        for (int i = 0; i < k; i++) {
//            windowSum += arr[i];
//        }
//
//        sum = windowSum;
//        for (int i = k; i < arr.length; i++) {
//            windowSum += arr[i] - arr[i-k];
//            sum = Math.max(windowSum, sum);
//        }
//        return sum;
    }
}
