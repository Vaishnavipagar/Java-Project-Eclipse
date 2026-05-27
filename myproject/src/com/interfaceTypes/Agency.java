package com.interfaceTypes;

public interface Agency
 {
	public void agencyName(String agency);//functional interface(single abstract)
	
    //default method allowed from java 8
	default void criminalName(String name,String offence)
	{
		System.out.println("This case is abount "+name);
		System.out.println("The offence is : "+offence);
	}
	//static method allowed from java 8
	static void agentName(String agent,String badgeNumber)
	{
		System.out.println("The officer handling this case is "+agent);
		System.out.println("The Badge Number of the officer is "+badgeNumber);
	}
}
