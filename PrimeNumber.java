package myprojects;

public class PrimeNumber {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int num=13;
		int result= isPrime(num);
		if(result==1)
		{
			System.out.println(num+" is Prime number");
		}
		else 
		{
			System.out.println(num+" is not Prime number");
		}
	

	}


public static int isPrime(int n) 
{
	
if(n<=1)
{
	return 0;
}
for(int i=2;i<=n/2;i++)
{
	if(n%i==0)
	{return 0;}
}
return 1;	


}}