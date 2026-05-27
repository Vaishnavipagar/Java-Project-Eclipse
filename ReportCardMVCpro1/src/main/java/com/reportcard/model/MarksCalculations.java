package com.reportcard.model;

public class MarksCalculations {
	
	public String calculate(int m,int h,int b,int p,int c)
	{
		int total = m+h+b+p+c;
		double percentage = (double)total/5;
		
		
		
		if(percentage >=90)
		{
			return "Apake Bacha Bahut Hosiyar Hai,Usko Mila Hai "+percentage+"%";
		}
		
		else if(percentage>=75 && percentage <=89){
			
			return "Apake Bacha ka performance aacha haim,thora mehant aur karana hai,Usko Mila Hai "+percentage+"%";
		}
		
		else if(percentage >=60 && percentage <=74)
		{
			return "Agar dhyan de toh aur acha kar sakta hai,Usko Mila Hai "+percentage+"%";

		}
		else if(percentage >=35 && percentage <=59)
		{
			return "Aapke bacha latakte latakte passs hua hai,Usko Mila Hai "+percentage+"%";

		}
		
		else {
			return "Iska kuch nhi hosakta,zindgi bhar ishi school me rahega,Usko Mila Hai "+percentage+"%";

		}
		
	}

}



