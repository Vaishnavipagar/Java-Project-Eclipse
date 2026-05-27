package Multiprocessing;

import java.io.IOException;


public class processExample {
	public static void main(String[] args) {
		try{
			Process p1=new ProcessBuilder("calc.exe").start();
			Process p2=new ProcessBuilder("notepad.exe").start();
           Process p3=new ProcessBuilder("C:\\Program Files (x86)\\Microsoft Office\\root\\Office16\\EXCEL.EXE").start();
          
           Process p4=new ProcessBuilder("C:\\Program Files (x86)\\Microsoft Office\\root\\Office16\\WINWORD.EXE").start();
           }catch(IOException e)
		{
			e.printStackTrace();
		}

	}

}
