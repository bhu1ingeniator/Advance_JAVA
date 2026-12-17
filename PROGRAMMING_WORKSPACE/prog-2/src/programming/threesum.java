package programming;

import java.util.ArrayList;
import java.util.Arrays;

public class threesum {

	public static void main(String[] args) {
        int[] a = {-1, 0, 1, 2, -1, -4};

        Arrays.sort(a);

        for (int i = 0; i < a.length - 2; i++) {
            for (int j = i + 1; j < a.length - 1; j++) {
                for (int k = j + 1; k < a.length; k++) {

                    if (a[i] + a[j] + a[k] == 0) {
                        System.out.println(a[i] + " " + a[j] + " " + a[k]);
                    }
                }
            }
        }
    }
}
