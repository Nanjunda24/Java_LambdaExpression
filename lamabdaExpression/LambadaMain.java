package lamabdaExpression;

abstract class A {
    
	String name = "Nanjunda K M";
	
	public abstract void getName();
		
}

@FunctionalInterface    // An interface having one abstract method know as functional interface or SAM
interface Person {
	
     void greet() ; // by default it is public abstract void greet();
}

//class B extends A{
//	public void getName() {
//		System.out.println("Name: " +name);  // also can we use super.name
//	} 
//}

@FunctionalInterface
interface Addition {
	int add(int x, int y);
}








public class LambadaMain {
	
	public static void main(String[] args) {
		
//		A obj = new B();
//		obj.getName();
		 
		//anonymous inner class / object
		A obj = new A() {   // instead of creating another class and extends , we can use like this to override the method of abstract class 
			public void getName() {   
				System.out.println("Name: "+name);
			}
		};
		 obj.getName();   // it works with abstract also and as well interface also if make class A interface it will work
		
		 
//		 Person p = new Person() {
//			 
//			public  void greet() {
//				 System.out.println("Hello Good evening from interface greet()!!");
//			 }
//		 };
//		 p.greet();
		 
//		 instead of writing code longer we can reduce the code size  by lambda expression 
		 
		 Person p = () ->{
			 
			 System.out.println("Hello Good evening from interface greet()!!"); //it works only for functional interface.
			 
		 };
			p.greet();  //lambda make  code shorter	
			
	  Addition obj2 = new Addition() {
		  
		  public int add(int x, int y) {
			  return x + y ;
		  }
		    
	  };
	  int result = obj2.add(23,45);
	  System.out.println("Sum: "+result);
	  
	  Addition obj3 = (int x, int y) ->{
		  return x+y;
	  };
	  
	 int sum =  obj3.add(12, 45);
	 
	 System.out.println("Calling from lambda expression: " +sum);
	  }
	}


