package com.miscExample;
//generic example
public class dandiya<T> {
	private T value;
	public T getValue() {
		return value;
	}
   public void setValue(T value) {
		this.value = value;
	}


	public static void main(String[] args) {
		dandiya<String> kapra=new dandiya<String>();
		kapra.setValue("kurti");
		System.out.println(kapra.getValue());
		
		dandiya<Integer> price=new dandiya<Integer>();
		price.setValue(2000);
		System.out.println(price.getValue());
		
		dandiya<Double> rating=new dandiya<Double>();
		rating.setValue(8.5);
		System.out.println(rating.getValue());
	}

}
