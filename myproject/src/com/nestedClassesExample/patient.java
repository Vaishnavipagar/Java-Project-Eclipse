package com.nestedClassesExample;

public class patient {
	private String issue1="Stomach Ache";
	static String issue2="Acidity";
	final String issue3="Vomiting";
	
	public void takleef()
	{  
		final int fees=500;//global
		class Doctor
		{
			
			public void treatment()
			{
				System.out.println("Kya Takleef hai Aapko?");
				System.out.println(issue1);
				System.out.println(issue2);
				System.out.println(issue3);
				
				System.out.println("Prescription");
				System.out.println("Injection");
				System.out.println("Pan-D");
				System.out.println("Avomin");
				System.out.println("Isabgol");
				System.out.println(fees);
				
			}//end of treatment
		}//end of doctor
		Doctor hathi=new Doctor();
		hathi.treatment();
		
	}
	public static void main(String[] args)
	{
		patient jethalal=new patient();
		jethalal.takleef();
	}

}
