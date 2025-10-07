package day12;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class DemoReflection {
	@SuppressWarnings("unused")
	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		// --- Part 1: Getting the Class object and its fields ---
        System.out.println("--- 1. Inspecting Fields and Types ---");
        Car car = new Car(123, "Honda Civic");

     // Get the Class object in three ways
        Class<?> carClass1 = car.getClass();
        Class<?> carClass2 = Car.class; // This is a compile-time construct.
        Class<?> carClass3 = Class.forName("day12.Car"); // This is a runtime operation.
		
     // Get all declared fields (including private)
        Field[] fields = carClass1.getDeclaredFields();
//        for (Field f : fields) {
//            System.out.println("Field Name: " + f.getName() + ", Type: " + f.getType());
//        }
        System.out.println();

        // --- Part 2: Accessing Constructors ---
        System.out.println("--- 2. Instantiating a Car using Reflection ---");
        // Get the constructor that takes an int and a String
        Constructor<?> constructor = carClass1.getConstructor(int.class, String.class);
        
        // Create a new instance using the constructor
        Car newCar = (Car) constructor.newInstance(456, "Toyota Camry");
        System.out.println("New Car Object created: " + newCar);
        System.out.println();
        
        // --- Part 3: Accessing Public and Private Methods ---
        System.out.println("--- 3. Invoking Methods using Reflection ---");
        // Access and invoke a public method
        Method setValuesMethod = carClass1.getMethod("setValues", int.class, String.class);
        setValuesMethod.invoke(newCar, 789, "Ford Mustang");
        System.out.println("Car object after setValues: " + newCar);

        // Access and invoke a private method
        Method privateMethod = carClass1.getDeclaredMethod("privateMethod");
        privateMethod.setAccessible(true); // Allow access to the private method
        privateMethod.invoke(newCar);
        System.out.println();
        
        // --- Part 4: Accessing Static Methods ---
        System.out.println("--- 4. Invoking a Static Method ---");
        // Get the static method
        Method staticMethod = carClass1.getMethod("staticMethod");
        // Invoke a static method by passing null as the object instance
        staticMethod.invoke(null);
		}
		
}
