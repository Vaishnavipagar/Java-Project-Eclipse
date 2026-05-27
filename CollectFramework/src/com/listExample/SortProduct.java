package com.listExample;
import java.util.Comparator;

public class SortProduct implements Comparator<productExample> {
	 
	    public int compare(productExample p1, productExample p2) {
	        return p1.getName().compareToIgnoreCase(p2.getName());  
	    }
	}


