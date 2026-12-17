package numberprogramms;

public class revstring {
	public static String reverse(String s)
	{
		if(s.length()<=1)
		{
		return s;
		}
		return reverse(s.substring(1))+s.charAt(0);
	}

	public static void main(String[] args) {
		
		String s = "JAVA";
		String res = reverse(s);
//		System.out.println("original string:"+s);
		System.out.println("reverse string:"+res);
		
	}
}
