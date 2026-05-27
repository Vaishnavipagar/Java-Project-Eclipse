package com.listExample;

import java.util.Comparator;

public class SortByName implements Comparator<DiwaliCracker>
{


	public int compare(DiwaliCracker o1, DiwaliCracker o2) {

		return o1.getName().compareTo(o2.getName());
	}
             
}
