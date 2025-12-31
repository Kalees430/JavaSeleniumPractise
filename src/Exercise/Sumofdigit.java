package Exercise;

public class Sumofdigit {
public static void main(String[] args)
{
	int n=569;
	int sum=0;
	while(n!=0)
		{
		int r=n%10;
		sum=r+sum;
		n=n/10;
		}
	
System.out.println(sum);}
}
