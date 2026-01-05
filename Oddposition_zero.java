package myprojects;

public class Oddposition_zero {

public static void main(String[] args) {
			// TODO Auto-generated method stub
			int dummy=0,count=0,rem=0;
			int num=418291;int new_num=0,multiplier =1;
		int original_no=num;
			do
			{
			dummy=num%10;
			count++;
			num=num/10;		
			}while((num%10)!=0);
			System.out.println("Total count of digits in the number is "+count);
			for(int i=1;i<=count;i++)
			{	
				rem=original_no%10;
				original_no=original_no/10;
				if(i%2!=0)
		       {
				  rem=rem*0;
		       }
				  
				
		       new_num=new_num + (rem* multiplier);
		       multiplier=multiplier*10;
		       
		       
			
			
			}
			System.out.println( "The new number is "+new_num);}}