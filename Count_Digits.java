package myprojects;

public class Count_Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int number =93678;
	int num =0;
	int count=0;
	do
	{
	num=number%10;
	count++;
	number=number/10;		
	}while((number%10)!=0);
	System.out.println("Total count of digits in the number is "+count);
	}

}
