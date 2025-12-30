package myprojects;

public class Grading_System {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int marks=89;
if((marks>=90)&&(marks<=100)) 
{
	System.out.println("Grade : A");

}
else if((marks>=75)&&(marks<=89)) 
{
	System.out.println("Grade : B");

}
else if((marks>=50)&&(marks<=74)) 
{
	System.out.println("Grade : A");

}
else if(marks<=50)
{
	System.out.println("Failed");
}
else
	System.out.println("invalid marks");
}
}