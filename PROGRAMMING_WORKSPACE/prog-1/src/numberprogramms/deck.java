package numberprogramms;
//******************//
public class deck {

    public static void main(String[] args) {

        int[] deck =new int[] {1, 1, 2, 2, 3, 3};

        int[] freq = new int[10001];

        // Step 1: Count frequency
        for (int i = 0; i < deck.length; i++) {

            int num = deck[i];

            freq[num]++;
        }

        // Step 2: Find GCD
        int gcd = 0;

        for (int i = 0; i < freq.length; i++) {

            if (freq[i] > 0) {

                int a = gcd;
                int b = freq[i];

                // Find GCD using while loop
                while (b != 0) {

                    int temp = b;
                    b = a % b;
                    a = temp;
                }

                gcd = a;
            }
        }

        // Step 3: Print result
        if (gcd > 1) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}