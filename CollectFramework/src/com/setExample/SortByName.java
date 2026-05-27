package com.setExample;



import java.util.Comparator;

public class SortByName implements Comparator<Flights> {

 
    public int compare(Flights f1, Flights f2) {
        return f1.getName().compareTo(f2.getName());
    }

}

