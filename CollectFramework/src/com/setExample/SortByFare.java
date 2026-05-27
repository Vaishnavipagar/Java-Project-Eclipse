package com.setExample;

import java.util.Comparator;

public class SortByFare implements Comparator<Flights>{
	
             public int compare(Flights f1,Flights f2) {
            	 if(f1.getFare()>f2.getFare())
            	 {
            		 return 1;
            	 }
            	 else if(f1.getFare()<f2.getFare()) {
            		 return -1;
            	 }
            	 else {
            		 return 0;
            	 }
                	  
             }
}
