package slidingWindow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class distinctElementInWindowsK {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,4,2,3};
        int k = 4;

    }

    public static int distinctElements(int[] arr, int k){
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < k; i++) {
            set.add(arr[i]);
        }

        return set.size();
    }
}
