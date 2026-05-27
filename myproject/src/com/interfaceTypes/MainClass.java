package com.interfaceTypes;

public class MainClass {
	public static void main(String[] args)
	{
		Agency a=new Criminal();
		a.agencyName("Mumbai Police");
		
		a.criminalName("Carl","Serial Killer" );
		Agency.agentName("Inspector Zende", "MP007");
	}

}
