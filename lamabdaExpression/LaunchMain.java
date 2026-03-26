package lamabdaExpression;


class Phone{
	
	double  price =9000  ;
	String model  = "Oppo";
	
	public void display() {
		System.out.println("Phone price is:  " + price + "Rs"+ "\nModel is : " + model);
	}
		
	 class Person {   //class  inside class  :static 
		
		 int age  = 21;
		 String name  = "Nanjunda";
		 
		public void display() {
			System.out.println("My name is : "+ name + " \nMy age is : " +age );
		}
	}
}
public class LaunchMain {
	
	public static void main(String[] args) {
		
	
	Phone p = new Phone();  
    
	p.display();  
	
	System.out.println("-----------------------");
	
  //Phone.Person person = new Phone.Person();  //if we make Person class as static then only can access the properties and method of person class
     //Phone$Person.class :  this is a  class file for ====> person.java file 
	
   // another way of accessing  when class is non static 
  
  Phone.Person person = p.new Person();
  
  person.display();
	
	
	}

}
