//CONSOLE BASED USER INPUT VALIDATION AND DECISION MODULE
//key feature-> based on the input provided by user ,it checks whether the input is correct and meets the criteria or not

import java.util.*;
import java.lang.*;

//logic class
class InputValidator
{
	int age;
	int income;
	int empChoice;
	Scanner sc = new Scanner(System.in);
	String validInputChars = "0123456789";
	Status ageStatus,incomeStatus,empStatus,currentStatus;
	enum Status
	{
		OK,MANUAL_VERIFICATION,REJECTED,ACCEPTED,INVALID,IGNORED
	}
	
	public void getInfo()
	{
		System.out.print("AGE : ");getAge();
		System.out.print("INCOME : ");getIncome();
		System.out.print("EMPLOYMENT TYPE"+"\n"+"1.Student"+"\n"+"2.Salaried"+"\n"+"3.Self-employed"+"\n");
		System.out.print("Enter Choice : ");getEmploymentType();
		System.out.println("---------------------------------");
	}
	
	public int verifyInput(String data)
	{
	  int count = 0;
	  for(char c : data.toCharArray())               //converts the string data to char array and run loop for every char c
	  {
		  if(validInputChars.indexOf(c)>=0)
		  {
			  count+=1;
		  }
	  }
	  if(data.length()==count)
	  {
		  int newData = Integer.parseInt(data);
		  return newData;
	  }else{
		  invalidInputError(data);
		  return 0;
	  }
	}
	
	public void printStatus()
	{
		getStatus();
		System.out.print("Employment Status : "+ " -- ");
		System.out.println(empStatus);
		
		System.out.print("AGE : " + age + " -- ");
		System.out.println(ageStatus);
		
		System.out.print("INCOME : " + income + " -- ");
		System.out.println(incomeStatus);
	}
	
	public void printResult(Status currLocal)
	{
		System.out.println("-------------------------");
		System.out.println("Final Status : "+currLocal);
	}
	
	public void invalidInputError(String errData)
	{
		System.out.println();
		System.out.println("Check **" +errData+"**");
		System.out.println("Enter valid information [input must only consist of numbers from 0-9]");
	    System.exit(0);
	}
	
	public void getStatus()
	{
		empStatus = verifyEmploymentChoice(empChoice);
		setStatus(empStatus);
		ageStatus = verifyAge(age);
		incomeStatus = verifyIncome(income,empChoice);
	}
	
	public void getResult()
	{
		currentStatus = giveResult(ageStatus,incomeStatus);
		printResult(currentStatus);
	}
	
	public void setStatus(Status localEmp)
	{
		if(localEmp == Status.INVALID)
		{
			System.out.println(Status.INVALID +"choice"+"\n"+"Restart the application");
			System.exit(0);
		}
	}
	
	public Status giveResult(Status ageLocal,Status incomeLocal)
	{
		if(ageLocal == Status.INVALID || incomeLocal == Status.MANUAL_VERIFICATION)
		{
			return Status.MANUAL_VERIFICATION;
		}
		else if(ageLocal == Status.REJECTED || incomeLocal == Status.REJECTED)
		{
			return Status.REJECTED;
		}
		else
		{
			return Status.ACCEPTED;
		}
	}
	
	public int getAge()
	{
		age = verifyInput(sc.nextLine());
		return age;
	}
	
	public int getIncome()
	{
		income = verifyInput(sc.nextLine());
		return income;
	}
	
	public int getEmploymentType()
	{
		empChoice = verifyInput(sc.nextLine());
		return empChoice;
	}
	
    public Status verifyAge(int age)
	{
		int MIN_AGE = 18;
		int MAX_AGE = 60;
		if(age<MIN_AGE)
		{
            return Status.REJECTED;
		}
		else if(age>MAX_AGE)
		{
			return Status.MANUAL_VERIFICATION;
		}
		else
		{
			return Status.OK;
		}
	}
	
	public Status verifyIncome(int income,int choice)
	{
		final int MIN_INCOME=5000;
		final int MAX_INCOME=100000;
		
		if((income<MIN_INCOME && (choice==2||choice==3)))
		{
			return Status.REJECTED;
		}
		else if((income>MAX_INCOME&&(choice==1||choice==2||choice==3)))
		{
			return Status.MANUAL_VERIFICATION;
		}
		else if(choice==1)
		{
			return Status.IGNORED;
		}
		else
		{
			return Status.OK;
		}
	}
	
    public Status verifyEmploymentChoice(int choice)
	{
		if(choice<=0 || choice>3)
		{
			return Status.INVALID;
		}
		else
		{
			return Status.OK;
		}
	}
	
}

//main class
public class InputValidation
{
   public static void main(String[] args)
   {
	   InputValidator iv = new InputValidator();
	   iv.getInfo();
	   iv.printStatus();
	   iv.getResult();
   }
}