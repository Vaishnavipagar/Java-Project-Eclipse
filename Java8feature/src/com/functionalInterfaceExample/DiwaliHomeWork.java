package com.functionalInterfaceExample;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiFunction;

public class DiwaliHomeWork {
	  public static Set<String> display(String s1, String s2) {
	        String[] words1 = s1.toLowerCase().split(" ");
	        String[] words2 = s2.toLowerCase().split(" ");
	        Set<String> common = new HashSet<>();

	        for (String w1 : words1) {
	            for (String w2 : words2) {
	                if (w1.equals(w2)) {
	                    common.add(w1);
	                }
	            }
	        }
	        return common;
	    }
	public static void main(String[] args) {
		BiFunction<String, String, Set<String>> bifu =DiwaliHomeWork::display;

        String sentence1 = "The festive time is around the corner";
        String sentence2 = "The Diwali festive is the best time to blast crackers in corner";

        Set<String> result = bifu.apply(sentence1, sentence2);

        System.out.println("Common words: " + result);
    }
		

	}


