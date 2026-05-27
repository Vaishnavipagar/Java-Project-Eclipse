package ExceptionHandling;

public class Product {
	String productName;
	int stock;
	
	public Product (String productName,int stock)
	{
		this.productName=productName;
		this.stock=stock;
		}
	public void buyproduct(int quantity) throws OutOfStockException
	{
		if(quantity>stock)
		{
			throw new OutOfStockException("sorry ," + productName +" is out of stock!");
			
		}
		else
		{
			stock -=quantity;
			System.out.println("purchase successful Remaining stock of "+productName+" "+stock);
		}
	}

}
