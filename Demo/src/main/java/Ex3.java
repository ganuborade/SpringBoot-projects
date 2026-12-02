import java.util.Arrays;

public class Ex3 {

	
	public static void main(String[] args) 
	{
		
		System.out.println(isAnagram("car", "rac"));
	}
	
	public static boolean isAnagram(String s1,String s2)
	{
		if(s1.length()!=s2.length())return false;
		
		int a[]=new int[256];
		
		for(int i=0;i<s1.length();i++)
		{
			a[s1.charAt(i)]++;
			a[s2.charAt(i)]--;
		}
		
		for(int e:a)
		{
			if(e!=0)
			{
				return false;
			}
		}
		
		return true;
	}
	
	
	
	
	
	
	
	
	
	
	
//	public static boolean isAnagram(String str1,String str2)
//	{
//		if(str1.length()!=str2.length())
//		{
//			return false;
//		}
//		char []c1=str1.toLowerCase().toCharArray();
//		char []c2=str2.toLowerCase().toCharArray();
//		
//		Arrays.sort(c1);
//		Arrays.sort(c2);
//		
//		return Arrays.equals(c1, c2);
//		
//	}
}
