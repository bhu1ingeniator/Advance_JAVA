package numbertheory;

public class q3 {
public static void main(String[] args) {
	
	int num = 123; 
    while (num >= 10) {

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + digit;

            num = num / 10;
        }

        num = sum;
    }
System.out.println(num);
    
}
}
