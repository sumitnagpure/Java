package day8;
	// Here T type variable is set for homogeneous List of Demographic Class Object
public class DemoGeneric <T>{
	// Objects declared for T type.
	T obj;
	//Constructor accepting the object of the T type objects
	//e.g. new DemoGeneric(100) --if-- Demographic<Integer> is declared. 
	public DemoGeneric(T obj) {
		this.obj=obj;
	}
	//Implementing this method to give the type of the Object.
	public String getType() {
//		return obj.getClass().getName(); //This also works
		return obj.getClass().getTypeName()+" for "+obj;
	}
	public static void main(String[] args) {
		
		//Declaring Object of Integer Type.
		DemoGeneric<Integer> iobj= new DemoGeneric<Integer>(100);
		//Declaring Object of String Type.		
		DemoGeneric<String> jobj= new DemoGeneric<String>("Java");
		
		System.out.println(iobj.getType());
		System.out.println(jobj.getType());
	}

}