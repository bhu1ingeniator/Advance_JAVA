package numbertheory;

public class q1 {

	public static void main(String[] args) {
		
		int num = 38;
        int sum = 0;
       int n  = num;
       int digit = 0;
       while(n>0)
       {
           digit++;
           n = n/10;
       }
       for(int i=0; i<digit; i++)
   {
          sum = num/10 + num%10;
   }      
    System.out.println(sum);
   }
   
}
