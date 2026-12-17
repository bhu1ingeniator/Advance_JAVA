package numberprogramms;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

public class l {

	public static void main(String[] args) {
		List <String> fruits = new ArrayList();
		fruits.add("apple");
		fruits.add("orange");
		fruits.add("mango");
		fruits.add("bannana");
		fruits.add("graps");
		
		System.out.println(fruits);
		
		System.out.println("--------------------------------");
		
		Collections.sort(fruits, Collections.reverseOrder());
		System.out.println(fruits);
	}
}
