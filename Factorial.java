package myprojects;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int number=5;
int fact=1;
int num=number;
while(num>=2)
{
	fact=fact*num;
	num=num-1;
}
System.out.println("Factorial of number "+number+" is "+fact);
	}

}
