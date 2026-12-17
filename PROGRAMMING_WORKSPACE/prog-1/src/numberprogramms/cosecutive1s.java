package numberprogramms;

public class cosecutive1s {

	public static void main(String[] args) {
		int[] nums = {1, 1, 0, 1, 1, 1};

        int i = 0;
        int count = 0;
        int maxCount = 0;

        while (i < nums.length) {

            if (nums[i] == 1) {
                count++;
            } else {
                count = 0;
            }

            if (count > maxCount) {
                maxCount = count;
            }

            i++;
        }

        System.out.println(maxCount);
    }
}
