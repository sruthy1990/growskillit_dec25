package myprojects;

public class SumofDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num =496;
int temp=num,rem=0,sum=0;
int digitCount=0;
while(temp>0)
{
	digitCount++;
	temp=temp/10;
}
System.out.println("The no digits "+digitCount);
for(int i=1;i<=digitCount;i++)
{
	temp=num;
	rem=temp%10;
	sum=sum+rem;
	num=num/10;
}
System.out.println("The sum of the digits in the number is "+sum);
	}

}
