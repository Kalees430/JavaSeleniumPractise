package Exercise;
//adding the zero in odd places when traverse from right
import java.util.*;
public class Output1 {

	public static void main(String[] args) {
	
Scanner s=new Scanner(System.in);
System.out.println("enter the number");
int n=s.nextInt();
int tem=n;
int rem=0;
int result=0;
int pos=1;
int placevalue=1;
while(n!=0)
{
	rem=n%10;
	
	if(pos%2==0)
	{
		result=result+rem*placevalue;
		
	}
	else
	{
		result=0*placevalue+result;
	}
	pos++;
	placevalue=placevalue*10;
	
	n=n/10;}
	}
	}


