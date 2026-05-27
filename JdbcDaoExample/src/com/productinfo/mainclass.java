package com.productinfo;

import com.productinfo.dao.ProductDao;
import com.productinfo.dao.ProductDaoImpl;
import com.productinfo.model.product;

public class mainclass {

	public static void main(String[] args) {
//		product pro1 = new product(1,"Nirma","Washing powder nirma",50);
//		product pro2 = new product(2,"5 star","Choclate",20);
//				
				ProductDao pd = new ProductDaoImpl();
//		         pd.addProduct(pro1);
//		         pd.addProduct(pro2);
	
		         product updatedPro1 = new product(1, "Nirma Advance", "Super clean formula", 60);

			        pd.updateProduct(updatedPro1);
	}

}
