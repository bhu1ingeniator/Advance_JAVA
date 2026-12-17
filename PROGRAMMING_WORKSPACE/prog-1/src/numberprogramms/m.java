package numberprogramms;

import java.util.Scanner;

public class m {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the number");
	int num = sc.nextInt();
	
	int temp = num;
	int sum = 0;
	int digit = 0;
	
	int n = num;
	while(num>0)
	{
		digit++;
		n = n/10;
	}
	
	while(temp>10)
	{
		int d = temp%10;
		int power  = 1;
		for(int i=0; i<=digit; i++)
		{
			power = power*digit;
		}
		sum = sum + power;
		temp = temp/10;
	}
	if(sum==num)
	{
		System.out.println("is a amstrong no:" +num);
	}
	else
	{
		System.out.println("is not a amstrong no:" +num);
	}
	sc.close();
}
}