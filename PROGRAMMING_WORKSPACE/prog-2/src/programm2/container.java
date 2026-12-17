////package programm2;
////
////public class container {
////
////		
////
////public class ContainerWithMostWater {
////
////    public static void main(String[] args) {
////
////        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
////        int maxArea = 0;
////
////        for (int i = 0; i < height.length; i++) {
////
////            // Second loop selects the second line
////            for (int j = i + 1; j < height.length; j++) {
////
////                int width = j - i;
////
////                // Find the smaller height
////                int minHeight;
////
////                if (height[i] < height[j]) {
////                    minHeight = height[i];
////                } else {
////                    minHeight = height[j];
////                }
////
////                // Calculate area
////                int area = width * minHeight;
////
////                // Update maximum area
////                if (area > maxArea) {
////                    maxArea = area;
////                }
////            }
////        }
////
////        System.out.println("Maximum Water Area: " + maxArea);
////    }
////}
////
////	}
////
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//public class LongestConsecutive {
//
//    public static void main(String[] args) {
//
//        int[] nums = {100, 4, 200, 1, 3, 2};
//
//        int maxLength = 0;
//
//        for (int i = 0; i < nums.length; i++) {
//
//            int count = 1;
//            int current = nums[i];
//
//            // Find the next consecutive number
//            while (true) {
//
//                boolean found = false;
//
//                for (int j = 0; j < nums.length; j++) {
//
//                    if (nums[j] == current + 1) {
//                        current++;
//                        count++;
//                        found = true;
//                        break;
//                    }
//                }
//
//                if (found == false) {
//                    break;
//                }
//            }
//
//            if (count > maxLength) {
//                maxLength = count;
//            }
//        }
//
//        System.out.println("Longest Consecutive Length: " + maxLength);
//    }
//}
//
