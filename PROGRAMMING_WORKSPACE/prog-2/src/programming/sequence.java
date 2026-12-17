////package programming;
////
////import java.util.Arrays;
////
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import java.util.TreeSet;
//
//public class sequence {
//	public static void main(String[] args) {
////		
////		int [] nums = {100,4,200,1,3,2};
////		int maxlength = 0;
////		
////		for(int i =0; i<nums.length; i++)
////		{
////			int count = 1;
////			int present = nums[i];
////			
////			while(true)
////			{
////				boolean found = false;
////				for(int j=0; j<nums.length; j++)
////				{
////					if(nums[j]==present+1)
////					{
////						present++;
////						count++;
////						found = true;
////						break;
////					}
////				}
////				if(found==false)
////				{
////					break;
////				}
////			}
////			if(count>maxlength)
////			{
////				maxlength=count;
////			}
////		}
////		System.out.println("long consecutive len="+ maxlength);
////	}
////}
//
//import java.util.List;
//
//import java.util.ArrayList;
//
//int [] nums = {100,4,200,1,3,2};
//
//TreeSet<Integer>ts = Arrays.stream(nums).boxed().collect(collectors.toCollection(TreeSet::new));
//List <Integer>l = new ArrayList(ts);
//
//int maxcount = 0;
//int count = 1;
//
//for(int i=0; i<i.size()-1; i++);
//{
//	if(l.get(i)==i.get(i+1)-1)
//		count++;
//	else
//		count = 1;
//	maxcount = Math.max(maxcount, count);
//}
//System.out.println(maxcount);
//}
//}