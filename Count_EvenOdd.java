package myprojects;

public class Count_EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number =936781;
		int num =0;
		int count=0;
		int count_even=0;
		int count_odd=0;
		System.out.println(" Number "+number);

		do
		{
		num=number%10;
		if(num%2==0)
		{
			count_even++;
		}
		else
		{
			count_odd++;
		}
		count++;
		number=number/10;		
		}while((number%10)!=0);
		
		System.out.println("Total count of digits in the number is "+count);
		System.out.println("Count of even number is "+count_even);
		System.out.println("Count of odd number is "+count_odd);

		}
	}


