package Exercise;
import java.util.*;

public class AddTrailingZero {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int temp=n;
		int digit=0;
		while(n!=0)
			{
			int r=n%10;
		digit++;
		n=n/10;}
	
int result=	temp*(int) (Math.pow(10, digit));
	
System.out.println(result);
}}
