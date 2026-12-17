package numberprogramms;

public class majoritynumber {

	public static void main(String[] args) {
		
				int[] nums = { 2, 4, 1, 2, 1, 2, 3, 2, 2 };

				int n = nums.length;

				for (int i = 0; i < nums.length; i++) {
					int count = 0;
					for (int j = 0; j < nums.length; j++) {
						if (nums[i] == nums[j]) {
							count++;
						}
					}
					if (count > n / 2) {
						System.out.println(nums[i]);
						return;
					}
				}
			}
	}

