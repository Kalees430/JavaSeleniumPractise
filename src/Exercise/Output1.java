package Exercise;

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
int mul=1;
while(n!=0)
{rem=n%10;
if(pos%2==0)
{result=rem*mul+result;
	}
else
{
	result=0*mul+result;}
pos++;
mul=mul*10;

	n=n/10;}
System.out.println(result);
	}}




