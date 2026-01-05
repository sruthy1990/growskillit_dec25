package myprojects;

public class TrailingZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=456;
int temp=num;
int digitCount=0;
while(temp>0)
{
	digitCount++;
	temp=temp/10;
}
for(int i=1;i<=digitCount;i++)
{
	num=num*10;
}
System.out.println("Number with trailing zeros based on the number of digits "+num);	
	}

}
