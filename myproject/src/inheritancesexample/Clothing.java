package inheritancesexample;

public class Clothing extends product {
 String size;
 
 public void clothing(int id,String name,double price,String size) {
	 this.id=id;
	 this.name=name;
	 this.price=price;
	 this.size=size;
	 
 }
 public void display() {
	 super.display();
	 System.out.println("Size:"+size);
 }
}
