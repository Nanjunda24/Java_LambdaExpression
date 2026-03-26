package lamabdaExpression;


class Parent {
	
	public void show() {
		System.out.println("Show() methods displaying from class A !!!");
	}
	
	public void greet() {
		System.out.println("Good morning!!!!");
	}
//	void display() {
//		
//	}
}

class Child extends  Parent {
	
	public void display() {
		System.out.println("Display() method displaying from class B ");
	}
}
public class Main {
	public static void main(String[] args) {
		
	
//    Parent p = new Child();  //upcasting : creating parent class reference for child class object 
//    
//    p.show();
//   p.display();  // we access specialized method of child class  with help  parent class reference so if want to access 
//                    // we need to convert parent class reference into child class reference this process called DownCasting.
//    ((Child) p).display();  //down casting  : to access specialized method of child classes.
//    
//    
//		   new Parent() ;  ==> This is anonymous object 
		
		Parent p = new Parent() {   // Anonymous inner class 
			
			public void show() {   //Override 
				System.out.println("Show() method calling from main methos");
			}
			
			public void display() {  // we can't access this method because Parent p type reference does have this method
				System.out.println("display() calling from main method");  // which ever members present in the Parent method we call
			}
		};  
		p.show();
//		p.display();    // we can't access
		
		
		new Parent() {   //Anonymous inner class 
			void display() {
				System.out.println("Hi ");
			}
		}.display();
}
}
